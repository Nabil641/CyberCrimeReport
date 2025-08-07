package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;

public final class policeDashboard_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public java.util.List<String> getDependants() {
    return _jspx_dependants;
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;

    try {
      response.setContentType("text/html");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("\n");
      out.write("<html>\n");
      out.write("<head>\n");
      out.write("  <title>Police Dashboard - Victim, Incident, and Suspect Details</title>\n");
      out.write("  <style>\n");
      out.write("    body {\n");
      out.write("      font-family: Arial, sans-serif;\n");
      out.write("      background: #f0f2f5;\n");
      out.write("      margin: 0;\n");
      out.write("      padding: 0;\n");
      out.write("    }\n");
      out.write("    .navbar {\n");
      out.write("      background-color: #001f3f;\n");
      out.write("      color: white;\n");
      out.write("      padding: 15px 30px;\n");
      out.write("      font-size: 20px;\n");
      out.write("      font-weight: bold;\n");
      out.write("    }\n");
      out.write("    h2 {\n");
      out.write("      text-align: center;\n");
      out.write("      margin-top: 30px;\n");
      out.write("      color: #333;\n");
      out.write("    }\n");
      out.write("    .chip-container {\n");
      out.write("      display: flex;\n");
      out.write("      flex-wrap: wrap;\n");
      out.write("      gap: 20px;\n");
      out.write("      justify-content: center;\n");
      out.write("      padding: 20px;\n");
      out.write("    }\n");
      out.write("    .chip {\n");
      out.write("      background: white;\n");
      out.write("      border-radius: 12px;\n");
      out.write("      box-shadow: 0 2px 8px rgba(0,0,0,0.12);\n");
      out.write("      padding: 18px;\n");
      out.write("      width: 350px;\n");
      out.write("      display: flex;\n");
      out.write("      flex-direction: column;\n");
      out.write("      gap: 10px;\n");
      out.write("      transition: box-shadow 0.3s ease;\n");
      out.write("    }\n");
      out.write("    .chip:hover {\n");
      out.write("      box-shadow: 0 6px 20px rgba(0,0,0,0.2);\n");
      out.write("    }\n");
      out.write("    .section {\n");
      out.write("      border-bottom: 1px solid #eee;\n");
      out.write("      padding-bottom: 8px;\n");
      out.write("    }\n");
      out.write("    .section h3 {\n");
      out.write("      margin: 0 0 8px 0;\n");
      out.write("      color: #007bff;\n");
      out.write("      font-size: 18px;\n");
      out.write("    }\n");
      out.write("    .field {\n");
      out.write("      font-size: 14px;\n");
      out.write("      color: #444;\n");
      out.write("      margin: 3px 0;\n");
      out.write("    }\n");
      out.write("    .field span.label {\n");
      out.write("      font-weight: 600;\n");
      out.write("      color: #222;\n");
      out.write("    }\n");
      out.write("    .suspect-photo {\n");
      out.write("      width: 100%;\n");
      out.write("      height: 180px;\n");
      out.write("      object-fit: cover;\n");
      out.write("      border-radius: 10px;\n");
      out.write("      margin-top: 10px;\n");
      out.write("      background: #ddd;\n");
      out.write("    }\n");
      out.write("  </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("\n");
      out.write("<div class=\"navbar\">Police Dashboard</div>\n");
      out.write("\n");
      out.write("<h2>Victim, Incident & Suspect Details</h2>\n");
      out.write("\n");
      out.write("<div class=\"chip-container\">\n");
      out.write("\n");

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

      out.write("\n");
      out.write("  <div class=\"chip\">\n");
      out.write("\n");
      out.write("    <div class=\"section\">\n");
      out.write("      <h3>Victim Details</h3>\n");
      out.write("      <div class=\"field\"><span class=\"label\">Name:</span> ");
      out.print( rs.getString("victim_name") );
      out.write("</div>\n");
      out.write("      <div class=\"field\"><span class=\"label\">Title:</span> ");
      out.print( rs.getString("title") );
      out.write("</div>\n");
      out.write("      <div class=\"field\"><span class=\"label\">Mobile:</span> ");
      out.print( rs.getString("mobile") );
      out.write("</div>\n");
      out.write("      <div class=\"field\"><span class=\"label\">DOB:</span> ");
      out.print( rs.getDate("dob") );
      out.write("</div>\n");
      out.write("      <div class=\"field\"><span class=\"label\">Gender:</span> ");
      out.print( rs.getString("gender") );
      out.write("</div>\n");
      out.write("      <div class=\"field\"><span class=\"label\">Email:</span> ");
      out.print( rs.getString("email_id") );
      out.write("</div>\n");
      out.write("      <div class=\"field\"><span class=\"label\">Family Member:</span> ");
      out.print( rs.getString("family_member_name") );
      out.write("</div>\n");
      out.write("      <div class=\"field\"><span class=\"label\">Address:</span> \n");
      out.write("        ");
      out.print( rs.getInt("house_no") + ", " + rs.getString("street_name") + ", " + rs.getString("colony") + ", " + rs.getString("city") + ", " + rs.getString("state") + ", " + rs.getString("country") + " - " + rs.getString("pincode") );
      out.write("\n");
      out.write("      </div>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    <div class=\"section\">\n");
      out.write("      <h3>Incident Details</h3>\n");
      out.write("      <div class=\"field\"><span class=\"label\">Incident ID:</span> ");
      out.print( rs.getInt("incident_id") );
      out.write("</div>\n");
      out.write("      <div class=\"field\"><span class=\"label\">Category:</span> ");
      out.print( rs.getString("complaint_category") );
      out.write(' ');
 
         String oc = rs.getString("other_category");
         if(oc != null && !oc.trim().isEmpty()) out.print("(" + oc + ")");
      
      out.write("</div>\n");
      out.write("      <div class=\"field\"><span class=\"label\">Subcategory:</span> ");
      out.print( rs.getString("sub_category") );
      out.write(' ');
 
         String osc = rs.getString("other_subcategory");
         if(osc != null && !osc.trim().isEmpty()) out.print("(" + osc + ")");
      
      out.write("</div>\n");
      out.write("      <div class=\"field\"><span class=\"label\">Date:</span> ");
      out.print( rs.getTimestamp("date_of_incident") );
      out.write("</div>\n");
      out.write("      <div class=\"field\"><span class=\"label\">Occurred at:</span> ");
      out.print( rs.getString("incident_occur") );
      out.write("</div>\n");
      out.write("      <div class=\"field\"><span class=\"label\">Occur ID:</span> ");
      out.print( rs.getString("occur_id") );
      out.write("</div>\n");
      out.write("      <div class=\"field\"><span class=\"label\">Detail:</span> ");
      out.print( rs.getString("incident_detail") );
      out.write("</div>\n");
      out.write("      <div class=\"field\"><span class=\"label\">Evidence:</span> ");
      out.print( rs.getString("evidence") );
      out.write("</div>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    <div class=\"section\">\n");
      out.write("      <h3>Suspect Details</h3>\n");
      out.write("      ");

        String photo = rs.getString("photo");
        if (photo == null || photo.trim().isEmpty()) {
          photo = blankImage;
        }
      
      out.write("\n");
      out.write("      <img src=\"");
      out.print( photo );
      out.write("\" alt=\"Suspect Photo\" class=\"suspect-photo\" />\n");
      out.write("      <div class=\"field\"><span class=\"label\">Name:</span> ");
      out.print( rs.getString("suspect_name") != null ? rs.getString("suspect_name") : "N/A" );
      out.write("</div>\n");
      out.write("      <div class=\"field\"><span class=\"label\">Any ID:</span> ");
      out.print( rs.getString("any_id") != null ? rs.getString("any_id") : "N/A" );
      out.write("</div>\n");
      out.write("      <div class=\"field\"><span class=\"label\">ID No:</span> ");
      out.print( rs.getInt("id_no") != 0 ? rs.getInt("id_no") : "N/A" );
      out.write("</div>\n");
      out.write("      <div class=\"field\"><span class=\"label\">Address:</span> ");
      out.print( rs.getString("suspect_address") != null ? rs.getString("suspect_address") : "N/A" );
      out.write("</div>\n");
      out.write("      <div class=\"field\"><span class=\"label\">Description:</span> ");
      out.print( rs.getString("suspect_description") != null ? rs.getString("suspect_description") : "N/A" );
      out.write("</div>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("  </div>\n");

    }
    con.close();
} catch(Exception e) {
    out.println("<p style='color:red;'>Error: " + e.getMessage() + "</p>");
}

      out.write("\n");
      out.write("\n");
      out.write("</div>\n");
      out.write("s\n");
      out.write("</body>\n");
      out.write("</html>\n");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          out.clearBuffer();
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
        else throw new ServletException(t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
