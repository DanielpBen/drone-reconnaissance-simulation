<%@ page import="com.dronerecon.ws.AreaGridTile" %>
<%@ page import="com.dronerecon.ws.DBManager" %>
<%@ page import="java.util.ArrayList" %>

<%
    String areaId = request.getParameter("area_id");

    DBManager oDBManager = new DBManager();

    oDBManager.DBLocation = System.getProperty("catalina.base")
            + "\\webapps\\dronereconportal\\db\\"
            + oDBManager.DBLocation;

    ArrayList<AreaGridTile> tiles = oDBManager.readAreaGridTiles(areaId);

    out.println("DB connected");

    AreaGridTile tileMaxR = null;
    AreaGridTile tileMaxG = null;
    int maxR = -1;
    int maxG = -1;

    for (AreaGridTile tile : tiles) {
        if (tile.r > maxR) {
            maxR = tile.r;
            tileMaxR = tile;
        }
        if (tile.g > maxG) {
            maxG = tile.g;
            tileMaxG = tile;
        }
    }

    if (tileMaxR != null) {
        out.println("Highest R tile x: " + tileMaxR.x + ", y: " + tileMaxR.y);
    }

    if (tileMaxG != null) {
        out.println("Highest G tile x: " + tileMaxG.x + ", y: " + tileMaxG.y);
    }
%>
