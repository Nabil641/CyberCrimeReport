

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/PoliceRegisterServlet")
public class PoliceRegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Database credentials and URL
    private static final String DB_URL = "jdbc:mysql://localhost:3306/cyberCrimeReport?useSSL=false";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "root";

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String badge = request.getParameter("badge");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String station = request.getParameter("station");
        String contact = request.getParameter("contact");
        String country = request.getParameter("country");
        String state = request.getParameter("state");
        String city = request.getParameter("city");

        // Simple server-side validation (you can enhance)
        if (badge == null || name == null || email == null || password == null ||
            station == null || contact == null || country == null || state == null || city == null ||
            badge.isEmpty() || name.isEmpty() || email.isEmpty() || password.isEmpty() ||
            station.isEmpty() || contact.isEmpty() || country.isEmpty() || state.isEmpty() || city.isEmpty()) {
            request.setAttribute("errorMsg", "All fields are required!");
            request.getRequestDispatcher("police_register.jsp").forward(request, response);
            return;
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            request.setAttribute("errorMsg", "JDBC Driver not found.");
            request.getRequestDispatcher("police_register.jsp").forward(request, response);
            return;
        }

        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {

            // Check if badge number or email already exists
            PreparedStatement checkStmt = con.prepareStatement("SELECT * FROM police WHERE badge_number = ? OR email = ?");
            checkStmt.setString(1, badge);
            checkStmt.setString(2, email);
            ResultSet rs = checkStmt.executeQuery();
            if (rs.next()) {
                request.setAttribute("errorMsg", "Badge number or email already registered!");
                request.getRequestDispatcher("police_register.jsp").forward(request, response);
                return;
            }

            // Insert new police record
            String sql = "INSERT INTO police (badge_number, name, email, password, station_name, contact_number, country, state, city) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, badge);
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setString(4, password); // **IMPORTANT: Hash password before production**
            ps.setString(5, station);
            ps.setString(6, contact);
            ps.setString(7, country);
            ps.setString(8, state);
            ps.setString(9, city);

            int row = ps.executeUpdate();

            if (row > 0) {
                request.setAttribute("successMsg", "Registration successful! Please login.");
                request.getRequestDispatcher("police_login.jsp").forward(request, response);
            } else {
                request.setAttribute("errorMsg", "Registration failed, try again.");
                request.getRequestDispatcher("police_register.jsp").forward(request, response);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("errorMsg", "Database error: " + e.getMessage());
            request.getRequestDispatcher("police_register.jsp").forward(request, response);
        }
    }
}
