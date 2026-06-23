<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Login - PrimeEventz</title>
    <link rel="stylesheet" href="styles/LoginUser.css">
</head>
<body>

    <% 
 		// Check if error message exists from servlet
        String errorMessage = (String) request.getAttribute("error");
        if (errorMessage != null) {
    %>
    
    <div class="error-message">
    		<%= errorMessage %>
    </div>
    		<!-- Dynamic error message shown if login fails -->
    <%}%>

    <div class="form-container">
        <form action="userLoginServlet" method="post">
            <h2>User Login</h2>
            
            <!-- Email Field -->
            <label for="email">Email:</label>
            <input type="email" id="email" name="email" required>

            <!-- Password Field with Toggle Button Inside -->
            <label for="password">Password:</label>
            <div class="password-container">
                <input type="password" id="password" name="password" required>
                <button type="button" class="toggle-password" onclick="togglePasswordVisibility()">
                    <i id="eye-icon" class="fa-solid fa-eye"></i>
                </button>
            </div>

            <!-- Submit Button -->
            <input type="submit" value="Login">

            <!-- Sign Up Link -->
            <p class="signup-link">Don't have an account? <a href="RegisterUser.jsp">Sign up</a></p>
            
        </form>
    </div>

    <!-- Font Awesome CDN for Icons -->
    <script src="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/js/all.min.js"></script>
    
    <script>
        // toggle password visibility
        
        function togglePasswordVisibility() {
            var passwordField = document.getElementById('password');
            var eyeIcon = document.getElementById('eye-icon');
			//=== checks whether its two operands are equal, returning a Boolean result
            if (passwordField.type === 'password'){
                passwordField.type = 'text';
                eyeIcon.classList.remove('fa-eye');
                eyeIcon.classList.add('fa-eye-slash');
            } else {
                passwordField.type = 'password';
                eyeIcon.classList.remove('fa-eye-slash');
                eyeIcon.classList.add('fa-eye');
            }
        }
    </script>

</body>
</html>
