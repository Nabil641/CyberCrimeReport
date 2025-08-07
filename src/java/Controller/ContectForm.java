
package Controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ContectForm", urlPatterns = {"/ContectForm"})
public class ContectForm extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException { 
             response.sendRedirect("contact.html");
        }
      public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
          
          String name = request.getParameter("name");
          String email = request.getParameter("email");
          String phone = request.getParameter("phone");
          String subject = request.getParameter("subject");
          String message = request.getParameter("message");
          
          Connection con = null;
          
          try{
              Class.forName("com.mysql.jdbc.Driver");
    System.out.println("Driver loaded");
    
    
     con = DriverManager.getConnection("jdbc:mysql://localhost:3306/cyberCrimeReport?useSSL=false", "root", "root");
     System.out.println("Connected");
     
            String sql = "INSERT INTO contact_messages (name, email, phone, subject, message) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement stmt = con.prepareStatement(sql);
     
            
            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.setString(3, phone);
            stmt.setString(4, subject);
            stmt.setString(5, message);
            
            int rows = stmt.executeUpdate();
            PrintWriter out = response.getWriter();
            if(rows > 0){
               // out.println("<h1>Mere dost Ho gaya.........!!!!!!!!!</h1>");
                response.sendRedirect("contact.html?status=success");
            }
            else{
               // out.println("<h1>Bhai Kuch to galat hua hai </h1>");
                response.sendRedirect("contact.html?status=error");
            }     
          }
          catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("<h2>Error: " + e.getMessage() + "</h2>");
        }
          finally{
              try {
                  con.close();
              } catch (SQLException ex) {
                  Logger.getLogger(ContectForm.class.getName()).log(Level.SEVERE, null, ex);
              }
            
          }
     
      }
    
}
