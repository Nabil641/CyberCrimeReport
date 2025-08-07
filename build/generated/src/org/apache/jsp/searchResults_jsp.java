package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.util.*;

public final class searchResults_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      response.setContentType("text/html; charset=UTF-8");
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
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html>\n");
      out.write("<head>\n");
      out.write("  <title>Search Results</title>\n");
      out.write("  <meta charset=\"UTF-8\" />\n");
      out.write("  <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\"/>\n");
      out.write("  <style>\n");
      out.write("    :root {\n");
      out.write("      --primary: #2c3e50;\n");
      out.write("      --secondary: #3498db;\n");
      out.write("      --accent: #e74c3c;\n");
      out.write("      --light: #ecf0f1;\n");
      out.write("      --dark: #2c3e50;\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    body {\n");
      out.write("      font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;\n");
      out.write("      margin: 0;\n");
      out.write("      padding: 0;\n");
      out.write("      background-color: #f9f9f9;\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    h2 {\n");
      out.write("      text-align: center;\n");
      out.write("      color: var(--primary);\n");
      out.write("      padding: 20px;\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    .container {\n");
      out.write("      display: flex;\n");
      out.write("      flex-wrap: wrap;\n");
      out.write("      justify-content: center;\n");
      out.write("      padding: 20px;\n");
      out.write("      gap: 20px;\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    .card {\n");
      out.write("      background: #fff;\n");
      out.write("      border-radius: 10px;\n");
      out.write("      box-shadow: 0 4px 10px rgba(0,0,0,0.1);\n");
      out.write("      padding: 20px;\n");
      out.write("      width: 320px;\n");
      out.write("      transition: transform 0.3s;\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    .card:hover {\n");
      out.write("      transform: translateY(-5px);\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    .chip {\n");
      out.write("      background-color: var(--secondary);\n");
      out.write("      color: white;\n");
      out.write("      padding: 6px 12px;\n");
      out.write("      border-radius: 20px;\n");
      out.write("      display: inline-block;\n");
      out.write("      font-size: 14px;\n");
      out.write("      margin: 4px 4px 8px 0;\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    .card p {\n");
      out.write("      margin: 8px 0;\n");
      out.write("      font-size: 15px;\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    .evidence {\n");
      out.write("      margin-top: 10px;\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    .evidence img {\n");
      out.write("      width: 100%;\n");
      out.write("      border-radius: 8px;\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    .evidence a {\n");
      out.write("      display: inline-block;\n");
      out.write("      margin-top: 8px;\n");
      out.write("      color: var(--secondary);\n");
      out.write("      font-weight: bold;\n");
      out.write("      text-decoration: none;\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    .no-results {\n");
      out.write("      text-align: center;\n");
      out.write("      color: var(--accent);\n");
      out.write("      font-weight: bold;\n");
      out.write("      margin-top: 50px;\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    /* Suspect Detail button styling */\n");
      out.write("    .suspect-btn {\n");
      out.write("      background-color: var(--accent);\n");
      out.write("      color: white;\n");
      out.write("      border: none;\n");
      out.write("      padding: 10px 18px;\n");
      out.write("      border-radius: 5px;\n");
      out.write("      cursor: pointer;\n");
      out.write("      font-size: 15px;\n");
      out.write("      margin-top: 15px;\n");
      out.write("      width: 100%;\n");
      out.write("      transition: background-color 0.3s;\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    .suspect-btn:hover {\n");
      out.write("      background-color: #c0392b;\n");
      out.write("    }\n");
      out.write("  </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("\n");
      out.write("  <h2>Search Results for Complaint Category</h2>\n");
      out.write("\n");
      out.write("  ");

    List<String[]> results = (List<String[]>) request.getAttribute("results");
    if (results == null || results.isEmpty()) {
  
      out.write("\n");
      out.write("    <div class=\"no-results\">No incidents found for the given category.</div>\n");
      out.write("  ");

    } else {
  
      out.write("\n");
      out.write("    <div class=\"container\">\n");
      out.write("      ");

        for (String[] row : results) {
          String evidence = row[7];
      
      out.write("\n");
      out.write("        <div class=\"card\">\n");
      out.write("          <div class=\"chip\">Incident ID: ");
      out.print( row[0] );
      out.write("</div>\n");
      out.write("          <div class=\"chip\">");
      out.print( row[1] );
      out.write("</div> <!-- Complaint Category -->\n");
      out.write("          <div class=\"chip\">Sub: ");
      out.print( row[2] );
      out.write("</div>\n");
      out.write("          <p><strong>Date:</strong> ");
      out.print( row[3] );
      out.write("</p>\n");
      out.write("          <p><strong>Location:</strong> ");
      out.print( row[4] );
      out.write("</p>\n");
      out.write("          <p><strong>Incident Code:</strong> ");
      out.print( row[5] );
      out.write("</p>\n");
      out.write("          <p><strong>Details:</strong> ");
      out.print( row[6] );
      out.write("</p>\n");
      out.write("\n");
      out.write("          <div class=\"evidence\">\n");
      out.write("            ");

              if (evidence != null && !evidence.isEmpty()) {
                  if (evidence.endsWith(".jpg") || evidence.endsWith(".jpeg") || evidence.endsWith(".png") || evidence.endsWith(".gif")) {
            
      out.write("\n");
      out.write("                    <img src=\"upload/");
      out.print( evidence );
      out.write("\" alt=\"Evidence Image\">\n");
      out.write("            ");

                  } else if (evidence.endsWith(".pdf")) {
            
      out.write("\n");
      out.write("                    <a href=\"upload/");
      out.print( evidence );
      out.write("\" target=\"_blank\">📄 View PDF</a>\n");
      out.write("            ");

                  } else {
            
      out.write("\n");
      out.write("                    <a href=\"upload/");
      out.print( evidence );
      out.write("\" target=\"_blank\">⬇ Download Evidence</a>\n");
      out.write("            ");

                  }
              } else {
            
      out.write("\n");
      out.write("                <p>No Evidence</p>\n");
      out.write("            ");

              }
            
      out.write("\n");
      out.write("          </div>\n");
      out.write("\n");
      out.write("          <!-- Suspect Detail Button Form -->\n");
      out.write("          <form action=\"SuspectDetail.jsp\" method=\"get\">\n");
      out.write("  <input type=\"hidden\" name=\"incidentId\" value=\"");
      out.print( row[0] );
      out.write("\" />\n");
      out.write("  <button type=\"submit\" class=\"suspect-btn\">Suspect Detail</button>\n");
      out.write("</form>\n");
      out.write("\n");
      out.write("        </div>\n");
      out.write("      ");

        }
      
      out.write("\n");
      out.write("    </div>\n");
      out.write("  ");

    }
  
      out.write("\n");
      out.write("\n");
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
