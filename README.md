
</head>
<body>

<h1>Drone Reconnaissance Simulation</h1>
<p><strong>Autonomous drone simulation using Java, JSP/Servlets, REST APIs, JSON, Tomcat, and real-time web visualization.</strong></p>

<p>
This project simulates an autonomous drone performing reconnaissance over a grid of terrain tiles. The system handles navigation logic, telemetry exchange, backend processing, and a dynamic visual web interface. It was developed as part of a multi-stage web systems engineering lab focusing on distributed systems and autonomy concepts.
</p>

<!-- FEATURES -->
<div class="section">
    <h2>🚀 Features</h2>

  <h3>Autonomous Navigation</h3>
  <ul>
    <li>Simulated drone movement over a 2D grid</li>
    <li>Deterministic sweep pattern for reconnaissance</li>
    <li>Edge and corner handling logic</li></li>
  </ul>

   <h3>RESTful Java Backend</h3>
    <ul>
        <li>Java servlet <code>DroneDataService</code> receives telemetry</li>
        <li>Calculates next waypoint and responds with JSON</li>
        <li>Communicates with external Drone Portal service (Part 2)</li>
    </ul>
    
  <h3>Web-Based Visualization</h3>
    <ul>
        <li><code>drone_sim.jsp</code> updates grid in real time</li>
        <li>JavaScript controls drone updates and color changes</li>
        <li>Clear UI feedback for flight path and completed tiles</li>
    </ul>

  <h3>Modular Architecture</h3>
    <ul>
        <li>Backend logic packaged into a standalone JAR</li>
        <li>Deployed via Tomcat in <code>WEB-INF/lib</code></li>
        <li>Separation of UI, logic, and backend service layers</li>
    </ul>

<!-- TECH STACK -->
<div class="section">
    <h2>🧩 Technology Stack</h2>
    <ul>
        <li><strong>Backend:</strong> Java, Servlets, Tomcat, JSON</li>
        <li><strong>Frontend:</strong> JSP, HTML, JavaScript, jQuery</li>
        <li><strong>Communication:</strong> REST API</li>
        <li><strong>Architecture:</strong> JAR deployment, webapps directory structure</li>
    </ul>
</div>

<!-- PROJECT STRUCTURE -->
<div class="section">
    <h2>📁 Project Structure</h2>

<pre>
dronerecon/
│
├── drone_launch.jsp          # Initializes drone environment
├── drone_sim.jsp             # Drone visualization & UI logic
│
├── js/
│   ├── dronesim.js           # Grid drawing + movement logic
│   ├── jquery.min.js         # jQuery library
│   └── webservice_client.js  # REST client wrapper
│
└── WEB-INF/
    ├── web.xml               # Servlet mappings
    └── lib/
         └── DroneDataService.jar   # Backend navigation logic
</pre>
</div>

<!-- NAVIGATION LOGIC -->
<div class="section">
    <h2>🛰 Navigation Algorithm Overview</h2>

<p>The drone's movement is calculated server-side using:</p>
<ul>
    <li>Current tile position</li>
    <li>Grid dimensions</li>
    <li>Sweep pattern logic</li>
    <li>Direction state</li>
</ul>

</pre>
</div>

<!-- OBJECTIVES -->
<div class="section">
    <h2>🎯 Learning & Engineering Objectives</h2>
    <ul>
        <li>Deploy Java servlets using Tomcat</li>
        <li>Use JSON for structured data exchange</li>
        <li>Model autonomous navigation behavior</li>
        <li>Integrate backend logic with real-time UI color visualization</li>
    </ul>
</div>

<!-- INSTALL/RUN -->
<div class="section">
    <h2>🔧 How to Run</h2>
    <ol>
        <li>Install Apache Tomcat</li>
        <li>Clone this repository into Tomcat’s <code>webapps</code> directory</li>
        <li>Place the JAR file into <code>WEB-INF/lib/</code></li>
        <li>Start Tomcat</li>
        <li>Open in browser:<br>
            <code>http://127.0.0.1:8080/dronerecon/drone_launch.jsp</code>
        </li>
    </ol>
</div>

<!-- CONTACT -->
<div class="section">
    <h2>📬 Contact</h2>
    <p><strong>Daniel Benson</strong><br>
    Email: <a href="mailto:danielpbenson@icloud.com">danielpbenson@icloud.com</a><br>
    Portfolio: <a href="https://DanielpBen.github.io" target="_blank">https://DanielpBen.github.io</a></p>
</div>


</body>
</html>

## Code Origin Disclaimer
This project was completed as part of CSIS 294 and includes both my original work and instructor-provided starter files. 
The following materials were provided by the instructor as part of the official project template:

- The entire initial `dronerecon` directory structure
- Template JSP files: `drone_launch.jsp` and `drone_sim.jsp` (with designated sections for student code)
- JavaScript files: `dronesim.js`, `jquery.min.js`, and `webservice_client.js`
- Template servlet file for `DroneDataService.java`
- The complete `dronereconportal` directory structure for Part 2
- Prebuilt database file: `dronedata.sqlite`
- Prewritten support classes: `DBManager.java`
- Template servlet file: `PortalDBService.java` (with designated “#######” sections for student implementation)

All logic that I implemented includes:

- Filling in all required code sections within `drone_launch.jsp` and `drone_sim.jsp`
- Completing the full backend logic in `DroneDataService.java`, including REST handling and JSON responses
- Creating the `AreaGridTile.java` class from scratch
- Implementing all required additions to `PortalDBService.java`
- Integrating Part 1 and Part 2 through REST calls
- Building the navigation logic, grid processing, and JSON exchange
- Creating the JAR files and deploying them into Tomcat
- Developing the HTML/JSP logic for `areasearch.jsp` and `arearesults.jsp`
- Producing all screenshots and final system output

All code in this repository that goes beyond the instructor-provided starter files—such as algorithmic logic, REST communication handling, JSP integrations, and documentation—is my own original work.

