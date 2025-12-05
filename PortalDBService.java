package com.dronerecon.ws;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.*;

public class PortalDBService extends HttpServlet{

    public void doGet(HttpServletRequest request,
                      HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json;charset=utf-8");
        response.addHeader("Access-Control-Allow-Origin", "*");

        PrintWriter out = response.getWriter();

		// ############
        String sAreaID = request.getParameter("area_id");
        int iTileX     = Integer.parseInt(request.getParameter("tilex"));
        int iTileY     = Integer.parseInt(request.getParameter("tiley"));
        int iR         = Integer.parseInt(request.getParameter("r"));
        int iG         = Integer.parseInt(request.getParameter("g"));
		// ############


		// ############
		// Instantiate a DBManager instance.
        DBManager oDBManager = new DBManager();
		// ############

        // Set DB location (Currently uses current DB file name and adds direct path from C drive before it).
        oDBManager.DBLocation = System.getProperty("catalina.base") + "\\webapps\\dronereconportal\\db\\" + oDBManager.DBLocation;
        //*** IMPORTANT: For Mac Users, comment out the above and use below line:
        //oDBManager.DBLocation = System.getProperty("catalina.base") + "/webapps/dronereconportal/db/" + oDBManager.DBLocation;


        // ############
		// Call insertAreaGridTile on db manager object and pass the 5 values from above.
        // ############


        // Response with confirmation of DB record written.
        out.println("{\"success\":true}");
    }
}

