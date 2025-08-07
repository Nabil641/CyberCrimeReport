<%-- 
    Document   : incidentform
    Created on : 19 Apr, 2025, 11:59:05 AM
    Author     : LHC
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Cyber Crime Report Form</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            padding: 20px;
        }
        form {
            width: 500px;
            margin: auto;
        }
        label {
            display: block;
            margin-top: 10px;
        }
        input, select, textarea {
            width: 100%;
            padding: 8px;
            margin-top: 5px;
        }
        input[type="submit"] {
            width: auto;
            margin-top: 15px;
            background-color: #4CAF50;
            color: white;
            border: none;
            cursor: pointer;
        }
        .hidden {
            display: none;
        }
    </style>

    <script>
        function updateSubCategories() {
            const category = document.getElementById("category").value;
            const subCategory = document.getElementById("subCategory");
            const otherCategoryInput = document.getElementById("otherCategoryInput");

            const subCategories = {
                "Cyber Crime Against Individuals": [
                    "Cyberstalking",
                    "Cyberbullying",
                    "Identity Theft",
                    "Phishing & Email Scams",
                    "Online Defamation",
                    "Obscene or Offensive Content",
                    "Other"
                ],
                "Cyber Crime Against Property": [
                    "Hacking",
                    "Data Theft",
                    "Cyber Vandalism",
                    "Virus/Worm Attacks",
                    "Denial of Service (DoS) Attacks",
                    "Other"
                ],
                "Cyber Crime Against Government or Society": [
                    "Cyber Terrorism",
                    "Cyber Warfare",
                    "Espionage",
                    "Spreading Misinformation",
                    "Other"
                ],
                "Cyber Crime Against Organizations": [
                    "Corporate Data Breaches",
                    "Ransomware Attacks",
                    "Business Email Compromise",
                    "Insider Threats",
                    "Other"
                ],
                "Other": ["Other"]
            };

            // Reset sub-categories
            subCategory.innerHTML = '<option value="">Select Sub-category</option>';

            if (category === "Other") {
                otherCategoryInput.classList.remove("hidden");
            } else {
                otherCategoryInput.classList.add("hidden");
            }

            if (subCategories[category]) {
                subCategories[category].forEach(function(item) {
                    const option = document.createElement("option");
                    option.value = item;
                    option.text = item;
                    subCategory.appendChild(option);
                });
            }

            // Trigger sub-category change in case it needs to show input
            checkOtherSubCategory();
        }

        function checkOtherSubCategory() {
            const subCategory = document.getElementById("subCategory").value;
            const otherSubCategoryInput = document.getElementById("otherSubCategoryInput");

            if (subCategory === "Other") {
                otherSubCategoryInput.classList.remove("hidden");
            } else {
                otherSubCategoryInput.classList.add("hidden");
            }
        }
    </script>
</head>
<body>

<h2>Cyber Crime Report Form</h2>

<form action="IncidentDetail" method="post">
    
    <input type="hidden" name="victimId" value="${param.victimId}">
    
    <label for="category">Category of Cyber Crime:</label>
    <select name="category" id="category" required onchange="updateSubCategories()">
        <option value="">Select Category</option>
        <option value="Cyber Crime Against Individuals">Cyber Crime Against Individuals</option>
        <option value="Cyber Crime Against Property">Cyber Crime Against Property</option>
        <option value="Cyber Crime Against Government or Society">Cyber Crime Against Government or Society</option>
        <option value="Cyber Crime Against Organizations">Cyber Crime Against Organizations</option>
        <option value="Other">Other</option>
    </select>

    <div id="otherCategoryInput" class="hidden">
        <label for="otherCategory">Specify Other Category:</label>
        <input type="text" name="otherCategory" id="otherCategory" placeholder="Enter custom category">
    </div>

    <label for="subCategory">Sub-category of Cyber Crime:</label>
    <select name="subCategory" id="subCategory" required onchange="checkOtherSubCategory()">
        <option value="">Select Sub-category</option>
    </select>

    <div id="otherSubCategoryInput" class="hidden">
        <label for="otherSubCategory">Specify Other Sub-category:</label>
        <input type="text" name="otherSubCategory" id="otherSubCategory" placeholder="Enter custom sub-category">
    </div>

    <label for="incidentDateTime">Date and Time of Incident:</label>
    <input type="datetime-local" name="incidentDateTime" id="incidentDateTime" required>

    <label for="location">Where did the incident occur?</label>
    <input type="text" name="location" id="location" placeholder="Enter location or platform (e.g., Facebook, Email)" required>

    <label for="incidentId">Incident / Occurrence ID (if any):</label>
    <input type="text" name="incidentOccurId" id="incidentId" placeholder="Enter Email/number/etc if available (optional)">

    <label for="details">Provide additional detail/message:</label>
    <textarea name="details" id="details" rows="5" placeholder="Enter details..." required></textarea>

    <label for="evidence">Evidence (Upload files):</label>
    <input type="file" name="evidence" id="evidence" multiple>

    <input type="submit" value="Submit Report">
</form>
</body>
</html>

