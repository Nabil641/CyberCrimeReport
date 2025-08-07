package Controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet(name = "ReportVictimDetail", urlPatterns = {"/ReportVictimDetail"})
public class ReportVictimDetail extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("index.html");
    }
    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
     
        
        String houseNo = null;
        String streetName = null;
        String tehsil = null;
        
        String title = request.getParameter("title");
        String name = request.getParameter("name");
        String mobile = request.getParameter("mobile");
        String dob = request.getParameter("dob");
        String gender = request.getParameter("gender");
        String email = request.getParameter("email");
        String relative = request.getParameter("relative");

               houseNo = request.getParameter("houseNo");
               streetName = request.getParameter("streetName");
        String colony = request.getParameter("colony");
        String city = request.getParameter("townCity");
               tehsil = request.getParameter("tehsil");
        String country = request.getParameter("country");
        String state = request.getParameter("state");
        String pincode = request.getParameter("pincode");

        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/cyberCrimeReport?useSSL=false", "root", "root");

            String sql = "INSERT INTO victim_detail (title, name, mobile, dob, gender, email_id, family_member_name, house_no, street_name, colony, city, tehsil, country, state, pincode) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement stmt = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);


            
            stmt.setString(1, title);
            stmt.setString(2, name);
            stmt.setString(3, mobile);
            stmt.setString(4, dob);
            stmt.setString(5, gender);
            stmt.setString(6, email);
            stmt.setString(7, relative);
            stmt.setString(8, houseNo);
            stmt.setString(9, streetName);
            stmt.setString(10, colony);
            stmt.setString(11, city);
            stmt.setString(12, tehsil);
            stmt.setString(13, country);
            stmt.setString(14, state);
            stmt.setString(15, pincode);

            int rows = stmt.executeUpdate();
        if (rows > 0) {
                // Get the generated victim_id
                ResultSet generatedKeys = stmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    int victimId = generatedKeys.getInt(1);  
                    
                    response.sendRedirect("incidentform.jsp?victimId=" + victimId);
                    System.out.println("victimmmmmmmmmmmmmmm id = "+victimId);
                }
            }  
 else {
                response.getWriter().println("<h3>Failed to submit details.</h3>");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("<h2>Error: " + e.getMessage() + "</h2>");
        }
    }
}
