
package Controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "RegisterUser", urlPatterns = {"/RegisterUser"})
public class RegisterUser extends HttpServlet {
       public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException { 
             response.sendRedirect("index.html");
        }
       public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        String fullname = request.getParameter("fullname");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String mobile = request.getParameter("mobile");
        String state = request.getParameter("state");
        Connection con = null;
        PreparedStatement pstmt = null;
        
        
        try {
    Class.forName("com.mysql.jdbc.Driver");
    System.out.println("Driver loaded");
    
    
     con = DriverManager.getConnection("jdbc:mysql://localhost:3306/cyberCrimeReport?useSSL=false", "root", "root");
     System.out.println("Connected");
     
     String sql = "INSERT INTO regUser (fullname, email, password, mobile, state) VALUES (?, ?, ?, ?, ?)";
            pstmt = con.prepareStatement(sql);
            
            pstmt.setString(1, fullname);
            pstmt.setString(2, email);
            pstmt.setString(3, password);
            pstmt.setString(4, mobile);
            pstmt.setString(5, state);
            
            int rowsAffected = pstmt.executeUpdate();
            
             if (rowsAffected > 0) {
               // response.getWriter().println("<h3>Registration successful!</h3>");
                  response.sendRedirect("Home.html");
            } else {
                response.getWriter().println("<h3>Error occurred. Try again!</h3>");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("<h3>Error: " + e.getMessage() + "</h3>");
        } finally {
            // Close resources
            try {
                if (pstmt != null) pstmt.close();
                if (con != null) con.close();
            } catch (SQLException se) {
                se.printStackTrace();
            }

        }
       }
}
