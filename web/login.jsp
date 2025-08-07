<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
  <title>Login Page</title>
  <style>
   
    :root {
      --primary: #2c3e50;
      --secondary: #3498db;
      --accent: #e74c3c;
      --light: #ecf0f1;
      --dark: #2c3e50;
      --success: #27ae60;
    }
    * {
      margin: 0;
      padding: 0;
      box-sizing: border-box;
      font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    }
    body {
      background-color: #ffffff;
      color: var(--dark);
      line-height: 1.6;
    }
    header {
      background-color: var(--primary);
      color: white;
      padding: 20px 0;
      box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
      position: sticky;
      top: 0;
      z-index: 100;
    }
    .header-container {
      width: 90%;
      max-width: 1200px;
      margin: 0 auto;
      display: flex;
      justify-content: space-between;
      align-items: center;
    }
    .logo {
      font-size: 24px;
      font-weight: 700;
      color: white;
    }
    .logo span {
      color: var(--secondary);
    }
    nav ul {
      display: flex;
      list-style: none;
    }
    nav ul li {
      margin-left: 30px;
    }
    nav ul li a {
      color: white;
      font-weight: 500;
      transition: color 0.3s ease;
    }
    nav ul li a:hover,
    nav ul li a.active {
      color: var(--secondary);
    }
    .auth-section {
      padding: 60px 0;
      background-color: #f9f9f9;
      min-height: calc(100vh - 80px);
      display: flex;
      align-items: center;
      justify-content: center;
    }
    .auth-card {
      background-color: white;
      padding: 40px;
      border-radius: 10px;
      box-shadow: 0 5px 15px rgba(0, 0, 0, 0.05);
      width: 100%;
      max-width: 450px;
    }
    .auth-card h2 {
      text-align: center;
      margin-bottom: 30px;
      color: var(--primary);
    }
    .auth-form .form-group {
      margin-bottom: 20px;
    }
    .auth-form label {
      display: block;
      margin-bottom: 8px;
      font-weight: 600;
    }
    .auth-form input {
      width: 100%;
      padding: 12px;
      border: 1px solid #ddd;
      border-radius: 5px;
      font-size: 16px;
    }
    .auth-form input:focus {
      border-color: var(--secondary);
      outline: none;
    }
    .btn-primary {
      background-color: var(--secondary);
      color: white;
      border: 2px solid var(--secondary);
      padding: 12px;
      border-radius: 5px;
      cursor: pointer;
      font-weight: 600;
      width: 100%;
      transition: all 0.3s ease;
      margin-top: 10px;
    }
    .btn-primary:hover {
      background-color: transparent;
      color: var(--secondary);
    }
    .error {
      color: var(--accent);
      text-align: center;
      margin-top: 15px;
    }
    .footer {
      text-align: center;
      margin-top: 20px;
    }
    .footer a {
      color: var(--secondary);
      font-weight: bold;
    }
    .footer a:hover {
      text-decoration: underline;
    }
  </style>
</head>
<body>

<!-- Header -->
<header>
  <div class="header-container">
    <div class="logo">Cyber<span>Safe</span></div>
    <nav>
      <ul>
        <li><a href="Home.html" class="active">Home</a></li>
        <li><a href="userLogin.jsp">Report Crime</a></li>
        <li><a href="types.html">Crime Types</a></li>
        <li><a href="prevention.html">Prevention</a></li>
        <li><a href="contact.html">Contact</a></li>
        <li><a href="login.jsp">Login</a></li>
        <li><a href="index.html">Signup</a></li>
        <li><a href="searchCrime.jsp">Search Crime</a></li>
      </ul>
    </nav>
  </div>
</header>

<!-- Login Section -->
<section class="auth-section">
  <div class="auth-card">
    <h2>Login</h2>
    <form class="auth-form" action="LoginUser" method="post">
      <div class="form-group">
        <label for="email">Email (Login ID)</label>
        <input type="email" id="email" name="email" required placeholder="Enter your email">
      </div>
      <div class="form-group">
        <label for="password">Password</label>
        <input type="password" id="password" name="password" required placeholder="Enter your password">
      </div>
      <input type="submit" value="Login" class="btn-primary">
    </form>

    <div class="error">
      <% 
        String error = request.getParameter("error");
        if ("1".equals(error)) {
      %>
        <p>Invalid email or password. Please try again.</p>
      <% } %>
    </div>

    <div class="footer">
      <p>Don't have an account? <a href="index.html">Register here</a></p>
    </div>
  </div>
</section>

</body>
</html>
