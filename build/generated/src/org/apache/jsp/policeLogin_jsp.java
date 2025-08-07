package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class policeLogin_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      response.setContentType("text/html;charset=UTF-8");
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
      out.write("<!DOCTYPE html>\n");
      out.write("<html lang=\"en\">\n");
      out.write("<head>\n");
      out.write("    <meta charset=\"UTF-8\" />\n");
      out.write("    <title>Police Login - CyberSafe</title>\n");
      out.write("    <link rel=\"stylesheet\" href=\"style.css\" />\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("    <header>\n");
      out.write("        <div class=\"container header-container\">\n");
      out.write("            <div class=\"logo\">Cyber<span>Safe</span></div>\n");
      out.write("            <nav>\n");
      out.write("                <ul>\n");
      out.write("                    <li><a href=\"Home.html\">Home</a></li>\n");
      out.write("                    <li><a href=\"userLogin.html\">Report Crime</a></li>\n");
      out.write("                    <li><a href=\"types.html\">Crime Types</a></li>\n");
      out.write("                    <li><a href=\"prevention.html\">Prevention</a></li>\n");
      out.write("                    <li><a href=\"contact.html\">Contact</a></li>\n");
      out.write("                    <li><a href=\"userLogin.html\">Login</a></li>\n");
      out.write("                    <li><a href=\"index.html\">Signup</a></li>\n");
      out.write("                    <li><a href=\"searchCrime.jsp\">Search Crime</a></li>\n");
      out.write("                    <li><a href=\"adminLogin.jsp\">Admin Login</a></li>\n");
      out.write("                </ul>\n");
      out.write("            </nav>\n");
      out.write("        </div>\n");
      out.write("    </header>\n");
      out.write("\n");
      out.write("    <section class=\"container\" style=\"max-width: 400px; margin: 50px auto;\">\n");
      out.write("        <h2 style=\"text-align: center; margin-bottom: 20px;\">Police Login</h2>\n");
      out.write("\n");
      out.write("        ");
 String errorMsg = (String) request.getAttribute("errorMsg");
           String successMsg = (String) request.getAttribute("successMsg");
        
      out.write("\n");
      out.write("        ");
 if (errorMsg != null) { 
      out.write("\n");
      out.write("            <div style=\"color: red; text-align: center; margin-bottom: 15px;\">");
      out.print( errorMsg );
      out.write("</div>\n");
      out.write("        ");
 } 
      out.write("\n");
      out.write("        ");
 if (successMsg != null) { 
      out.write("\n");
      out.write("            <div style=\"color: green; text-align: center; margin-bottom: 15px;\">");
      out.print( successMsg );
      out.write("</div>\n");
      out.write("        ");
 } 
      out.write("\n");
      out.write("\n");
      out.write("        <form action=\"PoliceLoginServlet\" method=\"post\" style=\"display: flex; flex-direction: column; gap: 12px;\">\n");
      out.write("            <label for=\"badge\">Badge Number *</label>\n");
      out.write("            <input type=\"text\" id=\"badge\" name=\"badge\" required />\n");
      out.write("\n");
      out.write("            <label for=\"email\">Email *</label>\n");
      out.write("            <input type=\"email\" id=\"email\" name=\"email\" required />\n");
      out.write("\n");
      out.write("            <label for=\"password\">Password *</label>\n");
      out.write("            <input type=\"password\" id=\"password\" name=\"password\" required />\n");
      out.write("\n");
      out.write("            <input type=\"submit\" value=\"Login\" class=\"btn btn-primary\" />\n");
      out.write("        </form>\n");
      out.write("    </section>\n");
      out.write("\n");
      out.write("  \n");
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
