<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>User Profile Detail/Victim</title>
  <style>
    * {
      box-sizing: border-box;
      font-family: Arial, sans-serif;
    }

    body {
      background-color: #f1f1f1;
      margin: 0;
      padding: 0;
    }

    .container {
      max-width: 700px;
      margin: 40px auto;
      background-color: #fff;
      padding: 30px 40px;
      border-radius: 10px;
      box-shadow: 0 0 10px rgba(0,0,0,0.1);
    }

    h1, h2 {
      text-align: center;
      color: #333;
      margin-bottom: 20px;
    }

    .input-group {
      margin-bottom: 15px;
      display: flex;
      flex-direction: column;
    }

    .input-group label {
      margin-bottom: 6px;
      font-weight: bold;
    }

    .input-group input,
    .input-group select {
      padding: 10px;
      border: 1px solid #ccc;
      border-radius: 5px;
      font-size: 15px;
    }

    .input-group input:focus,
    .input-group select:focus {
      border-color: #0066cc;
      outline: none;
    }

    .submit-btn {
      text-align: center;
      margin-top: 20px;
    }

    .submit-btn button {
      background-color: #0066cc;
      color: #fff;
      padding: 12px 30px;
      font-size: 16px;
      border: none;
      border-radius: 6px;
      cursor: pointer;
      transition: background-color 0.3s ease;
    }

    .submit-btn button:hover {
      background-color: #004999;
    }
  </style>
</head>
<body>
  <div class="container">
    <h1>User Profile Detail / Victim</h1>

    <form action="ReportVictimDetail" method="POST">
      <h2>Personal Information</h2>
      
      <div class="input-group">
        <label for="title">Title:</label>
        <select id="title" name="title">
          <option value="mr">Mr.</option>
          <option value="ms">Ms.</option>
          <option value="shri">Shri</option>
        </select>
      </div>

      <div class="input-group">
        <label for="name">Full Name:</label>
        <input type="text" id="name" name="name" required>
      </div>

      <div class="input-group">
        <label for="mobile">Mobile Number:</label>
        <input type="text" id="mobile" name="mobile" required>
      </div>

      <div class="input-group">
        <label for="dob">Date of Birth:</label>
        <input type="date" id="dob" name="dob" required>
      </div>

      <div class="input-group">
        <label for="gender">Gender:</label>
        <select id="gender" name="gender">
          <option value="male">Male</option>
          <option value="female">Female</option>
          <option value="other">Other</option>
        </select>
      </div>

      <div class="input-group">
        <label for="email">Email Address:</label>
        <input type="email" id="email" name="email" required>
      </div>

      <div class="input-group">
        <label for="relative">Father/Mother/Spouse:</label>
        <input type="text" id="relative" name="relative" required>
      </div>

      <h2>Address Information</h2>

      <div class="input-group">
        <label for="houseNo">House No:</label>
        <input type="text" id="houseNo" name="houseNo" value="00">
      </div>

      <div class="input-group">
        <label for="streetName">Street Name:</label>
        <input type="text" id="streetName" name="streetName">
      </div>

      <div class="input-group">
        <label for="colony">Colony:</label>
        <input type="text" id="colony" name="colony" required>
      </div>

      <div class="input-group">
        <label for="townCity">Village/Town/City:</label>
        <input type="text" id="townCity" name="townCity" required>
      </div>

      <div class="input-group">
        <label for="tehsil">Tehsil:</label>
        <input type="text" id="tehsil" name="tehsil">
      </div>

      <div class="input-group">
        <label for="country">Country:</label>
        <input type="text" id="country" name="country" required>
      </div>

      <div class="input-group">
        <label for="state">State:</label>
        <input type="text" id="state" name="state" required>
      </div>

      <div class="input-group">
        <label for="district">District:</label>
        <input type="text" id="district" name="district">
      </div>

      <div class="input-group">
        <label for="pincode">Pincode:</label>
        <input type="text" id="pincode" name="pincode" required>
      </div>

      <div class="submit-btn">
        <button type="submit">Submit</button>
      </div>
    </form>
  </div>
</body>
</html>
