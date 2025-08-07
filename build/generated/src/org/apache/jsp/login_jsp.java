package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class login_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("  <meta charset=\"UTF-8\" />\n");
      out.write("  <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\"/>\n");
      out.write("  <title>Login Page</title>\n");
      out.write("  <style>\n");
      out.write("   \n");
      out.write("    :root {\n");
      out.write("      --primary: #2c3e50;\n");
      out.write("      --secondary: #3498db;\n");
      out.write("      --accent: #e74c3c;\n");
      out.write("      --light: #ecf0f1;\n");
      out.write("      --dark: #2c3e50;\n");
      out.write("      --success: #27ae60;\n");
      out.write("    }\n");
      out.write("    * {\n");
      out.write("      margin: 0;\n");
      out.write("      padding: 0;\n");
      out.write("      box-sizing: border-box;\n");
      out.write("      font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;\n");
      out.write("    }\n");
      out.write("    body {\n");
      out.write("      background-color: #ffffff;\n");
      out.write("      color: var(--dark);\n");
      out.write("      line-height: 1.6;\n");
      out.write("    }\n");
      out.write("    header {\n");
      out.write("      background-color: var(--primary);\n");
      out.write("      color: white;\n");
      out.write("      padding: 20px 0;\n");
      out.write("      box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);\n");
      out.write("      position: sticky;\n");
      out.write("      top: 0;\n");
      out.write("      z-index: 100;\n");
      out.write("    }\n");
      out.write("    .header-container {\n");
      out.write("      width: 90%;\n");
      out.write("      max-width: 1200px;\n");
      out.write("      margin: 0 auto;\n");
      out.write("      display: flex;\n");
      out.write("      justify-content: space-between;\n");
      out.write("      align-items: center;\n");
      out.write("    }\n");
      out.write("    .logo {\n");
      out.write("      font-size: 24px;\n");
      out.write("      font-weight: 700;\n");
      out.write("      color: white;\n");
      out.write("    }\n");
      out.write("    .logo span {\n");
      out.write("      color: var(--secondary);\n");
      out.write("    }\n");
      out.write("    nav ul {\n");
      out.write("      display: flex;\n");
      out.write("      list-style: none;\n");
      out.write("    }\n");
      out.write("    nav ul li {\n");
      out.write("      margin-left: 30px;\n");
      out.write("    }\n");
      out.write("    nav ul li a {\n");
      out.write("      color: white;\n");
      out.write("      font-weight: 500;\n");
      out.write("      transition: color 0.3s ease;\n");
      out.write("    }\n");
      out.write("    nav ul li a:hover,\n");
      out.write("    nav ul li a.active {\n");
      out.write("      color: var(--secondary);\n");
      out.write("    }\n");
      out.write("    .auth-section {\n");
      out.write("      padding: 60px 0;\n");
      out.write("      background-color: #f9f9f9;\n");
      out.write("      min-height: calc(100vh - 80px);\n");
      out.write("      display: flex;\n");
      out.write("      align-items: center;\n");
      out.write("      justify-content: center;\n");
      out.write("    }\n");
      out.write("    .auth-card {\n");
      out.write("      background-color: white;\n");
      out.write("      padding: 40px;\n");
      out.write("      border-radius: 10px;\n");
      out.write("      box-shadow: 0 5px 15px rgba(0, 0, 0, 0.05);\n");
      out.write("      width: 100%;\n");
      out.write("      max-width: 450px;\n");
      out.write("    }\n");
      out.write("    .auth-card h2 {\n");
      out.write("      text-align: center;\n");
      out.write("      margin-bottom: 30px;\n");
      out.write("      color: var(--primary);\n");
      out.write("    }\n");
      out.write("    .auth-form .form-group {\n");
      out.write("      margin-bottom: 20px;\n");
      out.write("    }\n");
      out.write("    .auth-form label {\n");
      out.write("      display: block;\n");
      out.write("      margin-bottom: 8px;\n");
      out.write("      font-weight: 600;\n");
      out.write("    }\n");
      out.write("    .auth-form input {\n");
      out.write("      width: 100%;\n");
      out.write("      padding: 12px;\n");
      out.write("      border: 1px solid #ddd;\n");
      out.write("      border-radius: 5px;\n");
      out.write("      font-size: 16px;\n");
      out.write("    }\n");
      out.write("    .auth-form input:focus {\n");
      out.write("      border-color: var(--secondary);\n");
      out.write("      outline: none;\n");
      out.write("    }\n");
      out.write("    .btn-primary {\n");
      out.write("      background-color: var(--secondary);\n");
      out.write("      color: white;\n");
      out.write("      border: 2px solid var(--secondary);\n");
      out.write("      padding: 12px;\n");
      out.write("      border-radius: 5px;\n");
      out.write("      cursor: pointer;\n");
      out.write("      font-weight: 600;\n");
      out.write("      width: 100%;\n");
      out.write("      transition: all 0.3s ease;\n");
      out.write("      margin-top: 10px;\n");
      out.write("    }\n");
      out.write("    .btn-primary:hover {\n");
      out.write("      background-color: transparent;\n");
      out.write("      color: var(--secondary);\n");
      out.write("    }\n");
      out.write("    .error {\n");
      out.write("      color: var(--accent);\n");
      out.write("      text-align: center;\n");
      out.write("      margin-top: 15px;\n");
      out.write("    }\n");
      out.write("    .footer {\n");
      out.write("      text-align: center;\n");
      out.write("      margin-top: 20px;\n");
      out.write("    }\n");
      out.write("    .footer a {\n");
      out.write("      color: var(--secondary);\n");
      out.write("      font-weight: bold;\n");
      out.write("    }\n");
      out.write("    .footer a:hover {\n");
      out.write("      text-decoration: underline;\n");
      out.write("    }\n");
      out.write("  </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("\n");
      out.write("<!-- Header -->\n");
      out.write("<header>\n");
      out.write("  <div class=\"header-container\">\n");
      out.write("    <div class=\"logo\">Cyber<span>Safe</span></div>\n");
      out.write("    <nav>\n");
      out.write("      <ul>\n");
      out.write("        <li><a href=\"Home.html\" class=\"active\">Home</a></li>\n");
      out.write("        <li><a href=\"userLogin.jsp\">Report Crime</a></li>\n");
      out.write("        <li><a href=\"types.html\">Crime Types</a></li>\n");
      out.write("        <li><a href=\"prevention.html\">Prevention</a></li>\n");
      out.write("        <li><a href=\"contact.html\">Contact</a></li>\n");
      out.write("        <li><a href=\"login.jsp\">Login</a></li>\n");
      out.write("        <li><a href=\"index.html\">Signup</a></li>\n");
      out.write("        <li><a href=\"searchCrime.jsp\">Search Crime</a></li>\n");
      out.write("      </ul>\n");
      out.write("    </nav>\n");
      out.write("  </div>\n");
      out.write("</header>\n");
      out.write("\n");
      out.write("<!-- Login Section -->\n");
      out.write("<section class=\"auth-section\">\n");
      out.write("  <div class=\"auth-card\">\n");
      out.write("    <h2>Login</h2>\n");
      out.write("    <form class=\"auth-form\" action=\"LoginUser\" method=\"post\">\n");
      out.write("      <div class=\"form-group\">\n");
      out.write("        <label for=\"email\">Email (Login ID)</label>\n");
      out.write("        <input type=\"email\" id=\"email\" name=\"email\" required placeholder=\"Enter your email\">\n");
      out.write("      </div>\n");
      out.write("      <div class=\"form-group\">\n");
      out.write("        <label for=\"password\">Password</label>\n");
      out.write("        <input type=\"password\" id=\"password\" name=\"password\" required placeholder=\"Enter your password\">\n");
      out.write("      </div>\n");
      out.write("      <input type=\"submit\" value=\"Login\" class=\"btn-primary\">\n");
      out.write("    </form>\n");
      out.write("\n");
      out.write("    <div class=\"error\">\n");
      out.write("      ");
 
        String error = request.getParameter("error");
        if ("1".equals(error)) {
      
      out.write("\n");
      out.write("        <p>Invalid email or password. Please try again.</p>\n");
      out.write("      ");
 } 
      out.write("\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    <div class=\"footer\">\n");
      out.write("      <p>Don't have an account? <a href=\"index.html\">Register here</a></p>\n");
      out.write("    </div>\n");
      out.write("  </div>\n");
      out.write("</section>\n");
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
