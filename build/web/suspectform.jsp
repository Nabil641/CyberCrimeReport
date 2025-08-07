<%-- 
    Document   : suspectform
    Created on : 24 Apr, 2025, 1:00:28 PM
    Author     : LHC
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Suspect Detail Form</title>
    <link href="https://cdn.jsdelivr.net/npm/tailwindcss@2.2.19/dist/tailwind.min.css" rel="stylesheet">
</head>
<body class="bg-gray-100 min-h-screen flex items-center justify-center">
    <div class="bg-white shadow-2xl rounded-2xl w-full max-w-2xl p-8">
        <h1 class="text-3xl font-bold text-center text-gray-800 mb-6">Suspect Details</h1>
        
        <form action="SuspectDetail" method="post" enctype="multipart/form-data" class="space-y-5">
            
            <input type="hidden" name="incidentId" value="<%= request.getParameter("incidentId") %>">

            <div>
                <label class="block text-gray-700">Full Name</label>
                <input type="text" name="name" class="w-full p-2 border border-gray-300 rounded">
            </div>
            
            <div>
                <label class="block text-gray-700">Type of ID</label>
                <select name="anyId" class="w-full p-2 border border-gray-300 rounded">
                    <option value="">-- Select --</option>
                    <option value="Aadhar">Aadhar</option>
                    <option value="PAN">PAN</option>
                    <option value="Voter ID">Voter ID</option>
                    <option value="Driving License">Driving License</option>
                    <option value="Passport">Passport</option>
                    <option value="Other">Other</option>
                </select>
            </div>
            
            <div>
                <label class="block text-gray-700">ID Number</label>
                <input type="text" name="idno" class="w-full p-2 border border-gray-300 rounded">
            </div>
            
            <div>
                <label class="block text-gray-700">Photograph</label>
                <input type="file" name="photo" accept="image/*" class="w-full p-2 border border-gray-300 rounded">
            </div>
            
            <div>
                <label class="block text-gray-700">Address</label>
                <textarea name="address" rows="3" class="w-full p-2 border border-gray-300 rounded" ></textarea>
            </div>
            
            <div>
                <label class="block text-gray-700">Description / Suspect Behavior</label>
                <textarea name="description" rows="3" class="w-full p-2 border border-gray-300 rounded"></textarea>
            </div>
            
            
            <div class="text-center">
                <button type="submit" class="bg-blue-600 text-white px-6 py-2 rounded hover:bg-blue-700 transition">
                    Submit Suspect Info
                </button>
            </div>
        </form>
    </div>
</body>
</html>
