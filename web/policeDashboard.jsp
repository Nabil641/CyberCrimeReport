<%@ page import="java.sql.*" %>
<html>
<head>
  <title>Police Dashboard - Victim, Incident, and Suspect Details</title>
  <style>
    body {
      font-family: Arial, sans-serif;
      background: #f0f2f5;
      margin: 0;
      padding: 0;
    }
    .navbar {
      background-color: #001f3f;
      color: white;
      padding: 15px 30px;
      font-size: 20px;
      font-weight: bold;
    }
    h2 {
      text-align: center;
      margin-top: 30px;
      color: #333;
    }
    .chip-container {
      display: flex;
      flex-wrap: wrap;
      gap: 20px;
      justify-content: center;
      padding: 20px;
    }
    .chip {
      background: white;
      border-radius: 12px;
      box-shadow: 0 2px 8px rgba(0,0,0,0.12);
      padding: 18px;
      width: 350px;
      display: flex;
      flex-direction: column;
      gap: 10px;
      transition: box-shadow 0.3s ease;
    }
    .chip:hover {
      box-shadow: 0 6px 20px rgba(0,0,0,0.2);
    }
    .section {
      border-bottom: 1px solid #eee;
      padding-bottom: 8px;
    }
    .section h3 {
      margin: 0 0 8px 0;
      color: #007bff;
      font-size: 18px;
    }
    .field {
      font-size: 14px;
      color: #444;
      margin: 3px 0;
    }
    .field span.label {
      font-weight: 600;
      color: #222;
    }
    .suspect-photo {
      width: 100%;
      height: 180px;
      object-fit: cover;
      border-radius: 10px;
      margin-top: 10px;
      background: #ddd;
    }
  </style>
</head>
<body>

<div class="navbar">Police Dashboard</div>

<h2>Victim, Incident & Suspect Details</h2>

<div class="chip-container">

<%
try {
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/cyberCrimeReport?useSSL=false", "root", "root");

    String sql = "SELECT " +
        "v.id AS victim_id, v.title, v.name AS victim_name, v.mobile, v.dob, v.gender, v.email_id, v.family_member_name, " +
        "v.house_no, v.street_name, v.colony, v.city, v.tehsil, v.country, v.state, v.pincode, " +
        "i.incident_id, i.complaint_category, i.other_category, i.sub_category, i.other_subcategory, i.date_of_incident, " +
        "i.incident_occur, i.occur_id, i.detail AS incident_detail, i.evidence, " +
        "s.suspect_id, s.name AS suspect_name, s.any_id, s.id_no, s.photo, s.address AS suspect_address, s.description AS suspect_description " +
        "FROM victim_detail v " +
        "JOIN incident_detail i ON v.id = i.victim_id " +
        "LEFT JOIN suspect_detail s ON i.incident_id = s.incident_id " +
        "ORDER BY i.date_of_incident DESC";

    Statement stmt = con.createStatement();
    ResultSet rs = stmt.executeQuery(sql);

    String blankImage = "https://via.placeholder.com/350x180?text=No+Image";

    while (rs.next()) {
%>
  <div class="chip">

    <div class="section">
      <h3>Victim Details</h3>
      <div class="field"><span class="label">Name:</span> <%= rs.getString("victim_name") %></div>
      <div class="field"><span class="label">Title:</span> <%= rs.getString("title") %></div>
      <div class="field"><span class="label">Mobile:</span> <%= rs.getString("mobile") %></div>
      <div class="field"><span class="label">DOB:</span> <%= rs.getDate("dob") %></div>
      <div class="field"><span class="label">Gender:</span> <%= rs.getString("gender") %></div>
      <div class="field"><span class="label">Email:</span> <%= rs.getString("email_id") %></div>
      <div class="field"><span class="label">Family Member:</span> <%= rs.getString("family_member_name") %></div>
      <div class="field"><span class="label">Address:</span> 
        <%= rs.getInt("house_no") + ", " + rs.getString("street_name") + ", " + rs.getString("colony") + ", " + rs.getString("city") + ", " + rs.getString("state") + ", " + rs.getString("country") + " - " + rs.getString("pincode") %>
      </div>
    </div>

    <div class="section">
      <h3>Incident Details</h3>
      <div class="field"><span class="label">Incident ID:</span> <%= rs.getInt("incident_id") %></div>
      <div class="field"><span class="label">Category:</span> <%= rs.getString("complaint_category") %> <% 
         String oc = rs.getString("other_category");
         if(oc != null && !oc.trim().isEmpty()) out.print("(" + oc + ")");
      %></div>
      <div class="field"><span class="label">Subcategory:</span> <%= rs.getString("sub_category") %> <% 
         String osc = rs.getString("other_subcategory");
         if(osc != null && !osc.trim().isEmpty()) out.print("(" + osc + ")");
      %></div>
      <div class="field"><span class="label">Date:</span> <%= rs.getTimestamp("date_of_incident") %></div>
      <div class="field"><span class="label">Occurred at:</span> <%= rs.getString("incident_occur") %></div>
      <div class="field"><span class="label">Occur ID:</span> <%= rs.getString("occur_id") %></div>
      <div class="field"><span class="label">Detail:</span> <%= rs.getString("incident_detail") %></div>
      <div class="field"><span class="label">Evidence:</span> <%= rs.getString("evidence") %></div>
    </div>

    <div class="section">
      <h3>Suspect Details</h3>
      <%
        String photo = rs.getString("photo");
        if (photo == null || photo.trim().isEmpty()) {
          photo = blankImage;
        }
      %>
      <img src="<%= photo %>" alt="Suspect Photo" class="suspect-photo" />
      <div class="field"><span class="label">Name:</span> <%= rs.getString("suspect_name") != null ? rs.getString("suspect_name") : "N/A" %></div>
      <div class="field"><span class="label">Any ID:</span> <%= rs.getString("any_id") != null ? rs.getString("any_id") : "N/A" %></div>
      <div class="field"><span class="label">ID No:</span> <%= rs.getInt("id_no") != 0 ? rs.getInt("id_no") : "N/A" %></div>
      <div class="field"><span class="label">Address:</span> <%= rs.getString("suspect_address") != null ? rs.getString("suspect_address") : "N/A" %></div>
      <div class="field"><span class="label">Description:</span> <%= rs.getString("suspect_description") != null ? rs.getString("suspect_description") : "N/A" %></div>
    </div>

  </div>
<%
    }
    con.close();
} catch(Exception e) {
    out.println("<p style='color:red;'>Error: " + e.getMessage() + "</p>");
}
%>

</div>
s
</body>
</html>
