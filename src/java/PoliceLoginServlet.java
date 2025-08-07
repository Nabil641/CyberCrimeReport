import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/PoliceLoginServlet")
public class PoliceLoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

   
    private final String DB_URL = "jdbc:mysql://localhost:3306/cyberCrimeReport?useSSL=false";
    private final String DB_USER = "root";
    private final String DB_PASS = "root";

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String badge = request.getParameter("badge");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);

            String sql = "SELECT * FROM police WHERE badge_number = ? AND email = ? AND password = ?";
            pst = conn.prepareStatement(sql);
            pst.setString(1, badge);
            pst.setString(2, email);
            pst.setString(3, password);

            rs = pst.executeQuery();

            if (rs.next()) {
                // Login success, create session
                HttpSession session = request.getSession();
                session.setAttribute("policeBadge", badge);
                session.setAttribute("policeName", rs.getString("name"));
                session.setAttribute("policeEmail", email);

                // Redirect to police dashboard or homepage
                response.sendRedirect("policeDashboard.jsp");
                
            } else {
                // Login failed
                request.setAttribute("errorMsg", "Invalid badge number, email or password!");
                request.getRequestDispatcher("policeLogin.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMsg", "Server error, please try again later.");
            request.getRequestDispatcher("policeLogin.jsp").forward(request, response);
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception ignored) {}
            try { if (pst != null) pst.close(); } catch (Exception ignored) {}
            try { if (conn != null) conn.close(); } catch (Exception ignored) {}
        }
    }
}
