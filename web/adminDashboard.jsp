<%@ page import="java.sql.*, javax.servlet.http.*, javax.servlet.*" %>
<%@ page session="true" %>
<%
    String adminUser = (String) session.getAttribute("adminUser");
    if (adminUser == null) {
        response.sendRedirect("adminLogin.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
    <style>
        body { font-family: Arial; background: #f0f4f8; padding: 30px; }
        .container { max-width: 900px; margin: auto; background: white; padding: 20px; border-radius: 10px; }
        h2 { color: #2980b9; }
        .stats { display: flex; justify-content: space-around; margin: 30px 0; }
        .card { background: #3498db; color: white; padding: 20px; border-radius: 10px; width: 150px; text-align: center; }
        a { text-decoration: none; color: #2980b9; }
        nav { margin-bottom: 20px; }
        nav a { margin-right: 15px; font-weight: bold; }
    </style>
</head>
<body>
<div class="container">
    <nav>
        <a href="adminDashboard.jsp">Dashboard</a>
        <a href="ManageIncidentsServlet">Manage Incidents</a>
        <a href="ManageVictimsServlet">Manage Victims</a>
        <a href="ManageSuspectsServlet">Manage Suspects</a>
        <a href="AdminLogoutServlet">Logout</a>
    </nav>
    <h2>Welcome, <%= adminUser %></h2>

    <div class="stats">
    <%
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/cyberCrimeReport?useSSL=false", "root", "root");

            Statement stmt = con.createStatement();

            ResultSet rsInc = stmt.executeQuery("SELECT COUNT(*) FROM incident_detail");
            rsInc.next();
            int incidentCount = rsInc.getInt(1);

            ResultSet rsVic = stmt.executeQuery("SELECT COUNT(*) FROM victim_detail");
            rsVic.next();
            int victimCount = rsVic.getInt(1);

            ResultSet rsSus = stmt.executeQuery("SELECT COUNT(*) FROM suspect_detail");
            rsSus.next();
            int suspectCount = rsSus.getInt(1);

            rsInc.close(); rsVic.close(); rsSus.close();
            stmt.close();
            con.close();
    %>
        <div class="card">Incidents<br><strong><%= incidentCount %></strong></div>
        <div class="card">Victims<br><strong><%= victimCount %></strong></div>
        <div class="card">Suspects<br><strong><%= suspectCount %></strong></div>
    <%
        } catch (Exception e) {
            out.println("<p>Error loading stats</p>");
        }
    %>
    </div>
</div>
</body>
</html>
