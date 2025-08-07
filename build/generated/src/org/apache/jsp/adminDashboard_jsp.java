package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;
import javax.servlet.http.*;
import javax.servlet.*;

public final class adminDashboard_jsp extends org.apache.jasper.runtime.HttpJspBase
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

      out.write('\n');
      out.write('\n');

    String adminUser = (String) session.getAttribute("adminUser");
    if (adminUser == null) {
        response.sendRedirect("adminLogin.jsp");
        return;
    }

      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("<head>\n");
      out.write("    <title>Admin Dashboard</title>\n");
      out.write("    <style>\n");
      out.write("        body { font-family: Arial; background: #f0f4f8; padding: 30px; }\n");
      out.write("        .container { max-width: 900px; margin: auto; background: white; padding: 20px; border-radius: 10px; }\n");
      out.write("        h2 { color: #2980b9; }\n");
      out.write("        .stats { display: flex; justify-content: space-around; margin: 30px 0; }\n");
      out.write("        .card { background: #3498db; color: white; padding: 20px; border-radius: 10px; width: 150px; text-align: center; }\n");
      out.write("        a { text-decoration: none; color: #2980b9; }\n");
      out.write("        nav { margin-bottom: 20px; }\n");
      out.write("        nav a { margin-right: 15px; font-weight: bold; }\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("<div class=\"container\">\n");
      out.write("    <nav>\n");
      out.write("        <a href=\"adminDashboard.jsp\">Dashboard</a>\n");
      out.write("        <a href=\"ManageIncidentsServlet\">Manage Incidents</a>\n");
      out.write("        <a href=\"ManageVictimsServlet\">Manage Victims</a>\n");
      out.write("        <a href=\"ManageSuspectsServlet\">Manage Suspects</a>\n");
      out.write("        <a href=\"AdminLogoutServlet\">Logout</a>\n");
      out.write("    </nav>\n");
      out.write("    <h2>Welcome, ");
      out.print( adminUser );
      out.write("</h2>\n");
      out.write("\n");
      out.write("    <div class=\"stats\">\n");
      out.write("    ");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/cyberCrimeReport?useSSL=false", "root", "root");

            Statement stmt = con.createStatement();

            ResultSet rsInc = stmt.executeQuery("SELECT COUNT(*) FROM incident_detail");
            rsInc.next();
            int incidentCount = rsInc.getInt(1);

            ResultSet rsVic = stmt.executeQuery("SELECT COUNT(*) FROM victim_detail");
            rsVic.next();
            int victimCount = rsVic.getInt(1);

            ResultSet rsSus = stmt.executeQuery("SELECT COUNT(*) FROM suspect_detail");
            rsSus.next();
            int suspectCount = rsSus.getInt(1);

            rsInc.close(); rsVic.close(); rsSus.close();
            stmt.close();
            con.close();
    
      out.write("\n");
      out.write("        <div class=\"card\">Incidents<br><strong>");
      out.print( incidentCount );
      out.write("</strong></div>\n");
      out.write("        <div class=\"card\">Victims<br><strong>");
      out.print( victimCount );
      out.write("</strong></div>\n");
      out.write("        <div class=\"card\">Suspects<br><strong>");
      out.print( suspectCount );
      out.write("</strong></div>\n");
      out.write("    ");

        } catch (Exception e) {
            out.println("<p>Error loading stats</p>");
        }
    
      out.write("\n");
      out.write("    </div>\n");
      out.write("</div>\n");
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
