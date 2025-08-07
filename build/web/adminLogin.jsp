<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Login</title>
    <style>
        body { font-family: Arial; background: #f0f4f8; }
        .login-container {
            width: 320px; margin: 100px auto; padding: 30px; background: white; border-radius: 10px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
        }
        h2 { text-align: center; color: #2980b9; }
        input[type=text], input[type=password] {
            width: 100%; padding: 10px; margin: 10px 0; box-sizing: border-box;
            border: 1px solid #ccc; border-radius: 5px;
        }
        button {
            width: 100%; padding: 10px; background: #3498db; color: white; border: none; border-radius: 5px;
            cursor: pointer;
        }
        .error { color: red; text-align: center; }
    </style>
</head>
<body>
<div class="login-container">
    <h2>Admin Login</h2>
    <form action="AdminLoginServlet" method="post">
        <input type="text" name="username" placeholder="Username" required autofocus />
        <input type="password" name="password" placeholder="Password" required />
        <button type="submit">Login</button>
    </form>
    <%
        String errorMsg = (String) request.getAttribute("errorMsg");
        if (errorMsg != null) {
    %>
        <p class="error"><%= errorMsg %></p>
    <%
        }
    %>
</div>
</body>
</html>
