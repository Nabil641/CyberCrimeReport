package Controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "IncidentDetail", urlPatterns = {"/IncidentDetail"})
public class IncidentDetail extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException { 
             response.sendRedirect("index.html");
        }
    
    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String category = request.getParameter("category");
        String other_category = request.getParameter("otherCategory");
        String sub_category = request.getParameter("subCategory");
        String other_sub_category = request.getParameter("otherSubCategory");
        String incident_DateTime = request.getParameter("incidentDateTime");
        String incident_occur = request.getParameter("location");
        String occur_id = request.getParameter("incidentOccurId");
        String detail = request.getParameter("details");
        String evidence = request.getParameter("evidence");
        
        String victimId = request.getParameter("victimId");
        
        System.out.println("viccccccccccccccccccctiiiiiiiiiiiiiiiiiimmmmmmmmmmmm id ==== "+victimId);
        
        Connection con = null;
        PreparedStatement pst = null;
         // To hold the generated keys
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/cyberCrimeReport?useSSL=false", "root", "root");
            
            // Modify the query to request the generated keys
            String sql = "INSERT INTO incident_detail (victim_id, complaint_category, other_category, sub_category, other_subcategory, date_of_incident, incident_occur, occur_id, detail, evidence) "
                       + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            pst = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);  // Request generated keys
            pst.setString(1, victimId);
            pst.setString(2, category);
            pst.setString(3, other_category);
            pst.setString(4, sub_category);
            pst.setString(5, other_sub_category);
            pst.setString(6, incident_DateTime);
            pst.setString(7, incident_occur);
            pst.setString(8, occur_id);
            pst.setString(9, detail);
            pst.setString(10, evidence);
            
            // Execute the update
            int rows = pst.executeUpdate();
            
            if (rows > 0) {
                // Get the generated keys
                 ResultSet generatedKeys = pst.getGeneratedKeys();
                if (generatedKeys.next()) {
                    int incidentId = generatedKeys.getInt(1);
                    int generatedId = generatedKeys.getInt(1);  // Retrieve the generated ID (primary key)
                    // response.getWriter().println("<h1>Incident recorded successfully.</h1>");
                    response.sendRedirect("suspectform.jsp?incidentId=" +incidentId);
                }
            } else {
                response.getWriter().println("<h2>Failed to record incident</h2>");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("<h2>Error: " + e.getMessage() + "</h2>");
        } 
        }
    }
