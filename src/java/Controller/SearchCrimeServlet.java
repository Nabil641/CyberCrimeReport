
package Controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author LHC
 */
@WebServlet(name = "SearchCrimeServlet", urlPatterns = {"/SearchCrimeServlet"})
public class SearchCrimeServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String complaintCategory = request.getParameter("complaintCategory");
        List<String[]> resultList = new ArrayList<>();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/cyberCrimeReport?useSSL=false", "root", "root");

            String query = "SELECT * FROM incident_detail WHERE sub_category LIKE ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, "%" + complaintCategory + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String[] row = {
                    rs.getString("incident_id"),
                    rs.getString("complaint_category"),
                    rs.getString("sub_category"),
                    rs.getString("date_of_incident"),
                    rs.getString("incident_occur"),
                    rs.getString("occur_id"),
                    rs.getString("detail"),
                    rs.getString("evidence")
                };
                resultList.add(row);
            }

            request.setAttribute("results", resultList);
            RequestDispatcher rd = request.getRequestDispatcher("searchResults.jsp");
            rd.forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
