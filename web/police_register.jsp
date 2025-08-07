<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8" />
    <title>Police Registration - CyberSafe</title>
    <link rel="stylesheet" href="style.css" />
</head>
<body>
    <!-- Header -->
    <header>
        <div class="container header-container">
            <div class="logo">Cyber<span>Safe</span></div>
            <nav>
                <ul>
                    <li><a href="Home.html">Home</a></li>
                    <li><a href="userLogin.html">Report Crime</a></li>
                    <li><a href="types.html">Crime Types</a></li>
                    <li><a href="prevention.html">Prevention</a></li>
                    <li><a href="contact.html">Contact</a></li>
                    <li><a href="userLogin.html">Login</a></li>
                    <li><a href="index.html">Signup</a></li>
                    <li><a href="searchCrime.jsp">Search Crime</a></li>
                    <li><a href="adminLogin.jsp">Admin Login</a></li>
                </ul>
            </nav>
        </div>
    </header>

    <!-- Main Container -->
    <section class="container" style="max-width: 500px; margin: 40px auto;">
        <h2 style="text-align: center; margin-bottom: 20px;">Police Registration</h2>

        <% String errorMsg = (String) request.getAttribute("errorMsg");
           String successMsg = (String) request.getAttribute("successMsg");
        %>
        <% if (errorMsg != null) { %>
            <div style="color: red; text-align: center; margin-bottom: 15px;"><%= errorMsg %></div>
        <% } %>
        <% if (successMsg != null) { %>
            <div style="color: green; text-align: center; margin-bottom: 15px;"><%= successMsg %></div>
        <% } %>

        <form action="PoliceRegisterServlet" method="post" style="display: flex; flex-direction: column; gap: 12px;">
            <label for="badge">Badge Number *</label>
            <input type="text" id="badge" name="badge" required />

            <label for="name">Full Name *</label>
            <input type="text" id="name" name="name" required />

            <label for="email">Email *</label>
            <input type="email" id="email" name="email" required />

            <label for="password">Password *</label>
            <input type="password" id="password" name="password" required />

            <label for="station">Station Name *</label>
            <input type="text" id="station" name="station" required />

            <label for="contact">Contact Number *</label>
            <input type="text" id="contact" name="contact" required />

            <label for="country">Country *</label>
            <input type="text" id="country" name="country" required />

            <label for="state">State *</label>
            <input type="text" id="state" name="state" required />

            <label for="city">City/Area *</label>
            <input type="text" id="city" name="city" required />

            <input type="submit" value="Register" class="btn btn-primary" />
        </form>
    </section>

   
                
      

            
            
        
</body>
</html>
