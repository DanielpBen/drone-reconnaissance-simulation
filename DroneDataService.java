package com.dronerecon.ws;

        import jakarta.servlet.ServletException;
        import jakarta.servlet.http.HttpServlet;
        import jakarta.servlet.http.HttpServletRequest;
        import jakarta.servlet.http.HttpServletResponse;
        import java.io.*;
        import java.util.*;
        import java.security.SecureRandom;
        import java.net.URL;
        import java.io.BufferedReader;
        import java.io.InputStreamReader;

/**
 *
 * @author Daniel Benson:-)
 */
public class DroneDataService extends HttpServlet{


    public void doGet(HttpServletRequest request,
                      HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json;charset=utf-8");
        response.addHeader("Access-Control-Allow-Origin", "*");

        PrintWriter out = response.getWriter();

        // ##############################
        // 1. Get params passed in.

        // Get the following parameters from the request object and put them into strings:
        String sAreaID= request.getParameter("area_id");
        int iTileX = Integer.parseInt(request.getParameter("tilex"));
        int iTileY = Integer.parseInt(request.getParameter("tiley"));
        int iCols = Integer.parseInt(request.getParameter("totalcols"));
        int iRows = Integer.parseInt(request.getParameter("totalrows"));
        // ##############################

        int iR         = Integer.parseInt(request.getParameter("r"));
        int iG         = Integer.parseInt(request.getParameter("g"));

        String sServiceReturnJson = "";

        try {
            String sURL = "http://127.0.0.1:8080/dronereconportal/PortalDBService"
                    + "?area_id=" + sAreaID
                    + "&tilex=" + iTileX
                    + "&tiley=" + iTileY
                    + "&r=" + iR
                    + "&g=" + iG;

            URL url = new URL(sURL);
            BufferedReader br = new BufferedReader(new InputStreamReader(url.openStream()));

            String strTemp;
            while ((strTemp = br.readLine()) != null) {
                sServiceReturnJson += strTemp;
            }
            br.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }



        // ##############################
        // 2. Default value of beginning direction.

        String sDirection = "right";
        // ##############################



        // ##############################
        // 3. Calculate next drone move.

        //Check if on even row
        if(iTileY % 2 == 0){

            //Check if on last coloumn
            if(iTileX == iCols - 1){
                iTileY++;
                sDirection = "left";
                //not on last row, continue along x
            }else{
                iTileX++;
            }

        }else{
            //drone on odd row
            //check if drone on utmost left
            if(iTileX == 0){
                iTileY++;

            }else{
                //drone not on utmost left
                iTileX--;
                sDirection = "left";
            }
        }
        //check if drone is off grid
        if(iTileY >= iRows) {
            sDirection = "stop";
        }



        // ##############################
        // 4. Format & Return JSON string to caller.

        /* Return via out.println() a JSON string like this:
        {"area_id":"[area id from above]", "nextTileX":"[next tile x]", "nextTileY":"[next tile y]", "direction":"[direction string from above]"}
        */
        // ##############################
        String sReturnJSON = "{\"area_id\":\"" + sAreaID + "\", \"nextTileX\":\"" + iTileX + "\", \"nextTileY\":\"" + iTileY + "\", \"direction\":\"" + sDirection + "\"}";
        out.println(sReturnJSON);

    }
}

