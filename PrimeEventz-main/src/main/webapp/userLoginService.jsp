<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Service Provider Login - PrimeEventz</title>
    <link rel="stylesheet" href="styles/LoginUser.css">
</head>
<body>

    <div class="form-container">
        <form action="serviceLoginservlet" method="post">
            <h2>Service Provider Login</h2>

            <!-- Email -->
            <label for="email">Email:</label>
            <input type="email" id="email" name="Email" required placeholder="Enter your email address">

            <!-- Password -->
            <label for="password">Password:</label>
            <div class="password-container">
                <input type="password" id="password" name="Password" required placeholder="Enter your password">
                <button type="button" class="toggle-password" onclick="togglePasswordVisibility()">
                    <i id="eye-icon" class="fa-solid fa-eye"></i>
                </button>
            </div>

            <!-- Submit -->
            <input type="submit" value="Login">

            <!-- Register link -->
            <p class="signup-link">Don't have an account? <a href="insertService.jsp">Register here</a></p>
        </form>
    </div>

    <!-- Font Awesome for icon -->
    <script src="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/js/all.min.js"></script>
    <script>
        function togglePasswordVisibility() {
            var passwordField = document.getElementById('password');
            var eyeIcon = document.getElementById('eye-icon');

            if (passwordField.type === 'password') {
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
