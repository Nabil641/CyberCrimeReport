<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
  <title>Search Results</title>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
  <style>
    :root {
      --primary: #2c3e50;
      --secondary: #3498db;
      --accent: #e74c3c;
      --light: #ecf0f1;
      --dark: #2c3e50;
    }

    body {
      font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
      margin: 0;
      padding: 0;
      background-color: #f9f9f9;
    }

    h2 {
      text-align: center;
      color: var(--primary);
      padding: 20px;
    }

    .container {
      display: flex;
      flex-wrap: wrap;
      justify-content: center;
      padding: 20px;
      gap: 20px;
    }

    .card {
      background: #fff;
      border-radius: 10px;
      box-shadow: 0 4px 10px rgba(0,0,0,0.1);
      padding: 20px;
      width: 320px;
      transition: transform 0.3s;
    }

    .card:hover {
      transform: translateY(-5px);
    }

    .chip {
      background-color: var(--secondary);
      color: white;
      padding: 6px 12px;
      border-radius: 20px;
      display: inline-block;
      font-size: 14px;
      margin: 4px 4px 8px 0;
    }

    .card p {
      margin: 8px 0;
      font-size: 15px;
    }

    .evidence {
      margin-top: 10px;
    }

    .evidence img {
      width: 100%;
      border-radius: 8px;
    }

    .evidence a {
      display: inline-block;
      margin-top: 8px;
      color: var(--secondary);
      font-weight: bold;
      text-decoration: none;
    }

    .no-results {
      text-align: center;
      color: var(--accent);
      font-weight: bold;
      margin-top: 50px;
    }

    /* Suspect Detail button styling */
    .suspect-btn {
      background-color: var(--accent);
      color: white;
      border: none;
      padding: 10px 18px;
      border-radius: 5px;
      cursor: pointer;
      font-size: 15px;
      margin-top: 15px;
      width: 100%;
      transition: background-color 0.3s;
    }

    .suspect-btn:hover {
      background-color: #c0392b;
    }
  </style>
</head>
<body>

  <h2>Search Results for Complaint Category</h2>

  <%
    List<String[]> results = (List<String[]>) request.getAttribute("results");
    if (results == null || results.isEmpty()) {
  %>
    <div class="no-results">No incidents found for the given category.</div>
  <%
    } else {
  %>
    <div class="container">
      <%
        for (String[] row : results) {
          String evidence = row[7];
      %>
        <div class="card">
          <div class="chip">Incident ID: <%= row[0] %></div>
          <div class="chip"><%= row[1] %></div> <!-- Complaint Category -->
          <div class="chip">Sub: <%= row[2] %></div>
          <p><strong>Date:</strong> <%= row[3] %></p>
          <p><strong>Location:</strong> <%= row[4] %></p>
          <p><strong>Incident Code:</strong> <%= row[5] %></p>
          <p><strong>Details:</strong> <%= row[6] %></p>

          <div class="evidence">
            <%
              if (evidence != null && !evidence.isEmpty()) {
                  if (evidence.endsWith(".jpg") || evidence.endsWith(".jpeg") || evidence.endsWith(".png") || evidence.endsWith(".gif")) {
            %>
                    <img src="upload/<%= evidence %>" alt="Evidence Image">
            <%
                  } else if (evidence.endsWith(".pdf")) {
            %>
                    <a href="upload/<%= evidence %>" target="_blank">📄 View PDF</a>
            <%
                  } else {
            %>
                    <a href="upload/<%= evidence %>" target="_blank">⬇ Download Evidence</a>
            <%
                  }
              } else {
            %>
                <p>No Evidence</p>
            <%
              }
            %>
          </div>

          <!-- Suspect Detail Button Form -->
          <form action="SuspectDetail.jsp" method="get">
  <input type="hidden" name="incidentId" value="<%= row[0] %>" />
  <button type="submit" class="suspect-btn">Suspect Detail</button>
</form>

        </div>
      <%
        }
      %>
    </div>
  <%
    }
  %>

</body>
</html>
