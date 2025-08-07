<%@ page import="java.sql.*, java.util.*" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Suspect and Incident Detail</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f0f4f8;
            padding: 30px;
        }
        .container {
            background: white;
            padding: 20px;
            border-radius: 10px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
            max-width: 900px;
            margin: auto;
        }
        h2 {
            text-align: center;
            color: #2c3e50;
        }
        .section {
            margin-top: 30px;
        }
        .section h3 {
            color: #2980b9;
            margin-bottom: 10px;
        }
        .field {
            margin-bottom: 10px;
        }
        .field strong {
            display: inline-block;
            width: 150px;
        }
        img {
            max-width: 200px;
            border-radius: 8px;
        }
        .suspect-container {
            display: flex;
            align-items: flex-start;
            gap: 30px;
            margin-top: 20px;
        }
        .suspect-details {
            flex: 1;
        }
        .suspect-photo {
            width: 220px;
        }
    </style>
</head>
<body>

<div class="container">
<%
    String incidentId = request.getParameter("incidentId");

    if (incidentId != null && !incidentId.trim().isEmpty()) {
        Connection con = null;
        PreparedStatement pstIncident = null;
        PreparedStatement pstSuspect = null;
        ResultSet rsIncident = null;
        ResultSet rsSuspect = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/cyberCrimeReport?useSSL=false", "root", "root");

            // Fetch incident data
            String incidentSql = "SELECT * FROM incident_detail WHERE incident_id = ?";
            pstIncident = con.prepareStatement(incidentSql);
            pstIncident.setString(1, incidentId);
            rsIncident = pstIncident.executeQuery();

            // Fetch suspect data
            String suspectSql = "SELECT * FROM suspect_detail WHERE incident_id = ?";
            pstSuspect = con.prepareStatement(suspectSql);
            pstSuspect.setString(1, incidentId);
            rsSuspect = pstSuspect.executeQuery();

            if (rsIncident.next()) {
%>
    <h2>Incident and Suspect Details</h2>

    <div class="section">
        <h3>Incident Details</h3>
        <div class="field"><strong>Category:</strong> <%= rsIncident.getString("complaint_category") %></div>
        <div class="field"><strong>Sub-Category:</strong> <%= rsIncident.getString("sub_category") %></div>
        <div class="field"><strong>Date:</strong> <%= rsIncident.getString("date_of_incident") %></div>
        <div class="field"><strong>Location:</strong> <%= rsIncident.getString("incident_occur") %></div>
        <div class="field"><strong>Details:</strong> <%= rsIncident.getString("detail") %></div>
        <div class="field"><strong>Evidence:</strong>
            <%
                String evidence = rsIncident.getString("evidence");
                if (evidence != null && !evidence.isEmpty()) {
                    if (evidence.endsWith(".jpg") || evidence.endsWith(".jpeg") || evidence.endsWith(".png") || evidence.endsWith(".gif")) {
            %>
                <img src="upload/<%= evidence %>" alt="Evidence Image" />
            <%
                    } else {
            %>
                <a href="upload/<%= evidence %>" target="_blank">Download/View Evidence</a>
            <%
                    }
                } else {
                    out.print("No Evidence");
                }
            %>
        </div>
    </div>

    <div class="section">
        <h3>Suspect Details</h3>
        <%
            if (rsSuspect.next()) {
                String photo = rsSuspect.getString("photo");
        %>
        <div class="suspect-container">
            <div class="suspect-photo">
                <%
                    if (photo != null && !photo.trim().isEmpty()) {
                %>
                    <img src="upload/<%= photo %>" alt="Suspect Photo">
                <%
                    } else {
                %>
                    <img src="blank-photo.webp" alt="No Photo Available">
                <%
                    }
                %>
            </div>
            <div class="suspect-details">
                <div class="field"><strong>Name:</strong> <%= rsSuspect.getString("name") %></div>
                <div class="field"><strong>ID Type:</strong> <%= rsSuspect.getString("any_id") %></div>
                <div class="field"><strong>ID Number:</strong> <%= rsSuspect.getString("id_no") %></div>
                <div class="field"><strong>Address:</strong> <%= rsSuspect.getString("address") %></div>
                <div class="field"><strong>Description:</strong> <%= rsSuspect.getString("description") %></div>
            </div>
        </div>
        <%
            } else {
        %>
            <p>No suspect details found for this incident.</p>
        <%
            }
        %>
    </div>
<%
            } else {
%>
    <p>No incident found with ID: <%= incidentId %></p>
<%
            }
        } catch (Exception e) {
            out.println("<p>Error: " + e.getMessage() + "</p>");
            e.printStackTrace();
        } finally {
            try { if (rsIncident != null) rsIncident.close(); } catch (Exception e) {}
            try { if (rsSuspect != null) rsSuspect.close(); } catch (Exception e) {}
            try { if (pstIncident != null) pstIncident.close(); } catch (Exception e) {}
            try { if (pstSuspect != null) pstSuspect.close(); } catch (Exception e) {}
            try { if (con != null) con.close(); } catch (Exception e) {}
        }
    } else {
%>
    <p>No incident ID provided.</p>
<%
    }
%>

    <div style="text-align: center; margin-top: 30px;">
        <button onclick="history.back()" style="padding: 10px 20px; background-color: #3498db; color: white; border: none; border-radius: 5px; cursor: pointer;">
            ⬅ Back to Search Results
        </button>
    </div>
</div>
</body>
</html>
