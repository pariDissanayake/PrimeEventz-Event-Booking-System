<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Registration</title>
    <link rel="stylesheet" type="text/css" href="styles/RegisterUser.css">
</head>
<body>
    <div class="form-container">
        <h2>User Registration</h2>

        <% 
            String errorMessage = (String) request.getAttribute("errorMessage");
            if (errorMessage != null) { 
        %>
            <p style="color:red; text-align:center;"><%= errorMessage %></p>
        <% } %>

        <form action="userServlet" method="post" novalidate>
            <label for="name">Full Name:</label>
            <input type="text" id="name" name="name" required><br>

            <label for="email">Email:</label>
            <input type="email" id="email" name="email" onblur="checkEmailAvailability()" required>
            <span id="email-status" style="display:block; margin-bottom:10px;"></span>

            <label for="password">Password:</label>
            <div class="password-container">
                <input type="password" id="password" name="password" 
                    onkeyup="validatePassword(); checkPasswordMatch(); toggleShowText();"
                    required>
                <button type="button" class="toggle-password" onclick="togglePasswordVisibility('password', this)" style="display:none;">
                    Show
                </button>
            </div>
            <span id="password-validation-status" style="display:block; margin-bottom:5px;"></span>

            <label for="confirmPassword">Confirm Password:</label>
            <div class="password-container">
                <input type="password" id="confirmPassword" name="confirmPassword" 
                    onkeyup="checkPasswordMatch()" required>
                <button type="button" class="toggle-password" onclick="togglePasswordVisibility('confirmPassword', this)">
                    Show
                </button>
            </div>
            <span id="password-match-status" style="display:block; margin-bottom:10px;"></span>

            <label for="telephone">Telephone:</label>
            <input type="tel" id="telephone" name="telephone" pattern="\d{10}" title="Enter 10-digit phone number" required><br>

            <label for="address">Address:</label>
            <textarea id="address" name="address" rows="3" required></textarea><br>

            <input type="submit" value="Register">
        </form>
    </div>

<script>
function checkEmailAvailability() {
    const email = document.getElementById("email").value.trim();
    const status = document.getElementById("email-status");

    if (email === "") {
        status.textContent = "";
        return;
    }

    const xhr = new XMLHttpRequest();
    xhr.open("POST", "checkEmail", true);
    xhr.setRequestHeader("Content-type", "application/x-www-form-urlencoded");

    xhr.onreadystatechange = function () {
        if (xhr.readyState === 4 && xhr.status === 200) {
            if (xhr.responseText === "taken") {
                status.textContent = "This email already exists";
                status.style.color = "red";
            } else {
                status.textContent = "Email is available";
                status.style.color = "green";
            }
        }
    };

    xhr.send("email=" + encodeURIComponent(email));
}

function validatePassword() {
    const password = document.getElementById("password").value;
    const status = document.getElementById("password-validation-status");

    const regex = /^(?=.*[A-Z])(?=.*\d)(?=.*[@#$%^&+=])[A-Za-z\d@#$%^&+=]{8,}$/;

    if (password === "") {
        status.textContent = "";
        return;
    }

    if (regex.test(password)) {
        status.textContent = "✅ Password is valid";
        status.style.color = "green";
    } else {
        status.textContent = "❌ Must be 8+ characters with at least 1 uppercase, 1 number, and 1 special character";
        status.style.color = "red";
    }
}

function checkPasswordMatch() {
    const password = document.getElementById("password").value;
    const confirm = document.getElementById("confirmPassword").value;
    const status = document.getElementById("password-match-status");

    if (password === "" || confirm === "") {
        status.textContent = "";
        return;
    }

    if (password === confirm) {
        status.textContent = "✅ Passwords match";
        status.style.color = "green";
    } else {
        status.textContent = "❌ Passwords do not match";
        status.style.color = "red";
    }
}

function togglePasswordVisibility(inputId, btn) {
    const input = document.getElementById(inputId);
    if (input.type === "password") {
        input.type = "text";
        btn.textContent = "Hide";
    } else {
        input.type = "password";
        btn.textContent = "Show";
    }
}

function toggleShowText() {
    const passwordInput = document.getElementById("password");
    const toggleBtn = passwordInput.nextElementSibling;
    if (passwordInput.value.length > 0) {
        toggleBtn.style.display = "inline";
    } else {
        toggleBtn.style.display = "none";
    }
}

// Custom form validation on submit
document.querySelector('form').addEventListener('submit', function(e) {
    const password = document.getElementById("password").value;
    const confirm = document.getElementById("confirmPassword").value;
    const regex = /^(?=.*[A-Z])(?=.*\d)(?=.*[@#$%^&+=])[A-Za-z\d@#$%^&+=]{8,}$/;

    if (!regex.test(password)) {
        alert("Password must be at least 8 characters long, contain at least one uppercase letter, one number, and one special character.");
        e.preventDefault();
        return;
    }

    if (password !== confirm) {
        alert("Passwords do not match.");
        e.preventDefault();
        return;
    }
});
</script>
</body>
</html>
