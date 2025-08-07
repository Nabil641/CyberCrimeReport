package Controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

@MultipartConfig
@WebServlet(urlPatterns = {"/SuspectDetail"})
public class SuspectDetail extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("index.html");
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        Connection con = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            // Get form fields
            String name = request.getParameter("name");
            String IdName = request.getParameter("anyId");
            String IdNumber = request.getParameter("idno");
            String address = request.getParameter("address");
            String description = request.getParameter("description");
            String incident_id = request.getParameter("incidentId");

            // Handle file upload
            Part photoPart = request.getPart("photo");
            String fileName = "";
            if (photoPart != null && photoPart.getSize() > 0) {
                fileName = Paths.get(photoPart.getSubmittedFileName()).getFileName().toString();

                // Define upload path relative to your app's folder
                String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) {
                    uploadDir.mkdir();
                }

                // Save file on server
                photoPart.write(uploadPath + File.separator + fileName);
            }

            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/cyberCrimeReport?useSSL=false&allowPublicKeyRetrieval=true",
                "root",
                "root"
            );

            // Insert suspect info with incident_id FK and photo filename
            String sql = "INSERT INTO suspect_detail (name, any_id, id_no, photo, address, description, incident_id) VALUES (?, ?, ?, ?, ?, ?, ?)";
            stmt = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);

            stmt.setString(1, name);
            stmt.setString(2, IdName);
            stmt.setString(3, IdNumber);
            stmt.setString(4, fileName);
            stmt.setString(5, address);
            stmt.setString(6, description);
            stmt.setString(7, incident_id);

            int rows = stmt.executeUpdate();

            if (rows > 0) {
                rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    int generatedId = rs.getInt(1);
                    response.getWriter().println("<h2>Suspect details saved successfully!</h2>");
                }
            } else {
                response.getWriter().println("<h2>Failed to save suspect details.</h2>");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("<h2>Error: " + e.getMessage() + "</h2>");
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (con != null) con.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
}
