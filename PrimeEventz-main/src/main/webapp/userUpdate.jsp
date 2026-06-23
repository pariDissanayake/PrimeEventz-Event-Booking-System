<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
    PrimeEventzPKG.userModel user = (PrimeEventzPKG.userModel) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("userLogin.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Update User Details</title>
    <link rel="stylesheet" href="styles/userUpdate.css">
    <!-- Font Awesome -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
</head>
<body>

<jsp:include page="navbar.jsp" />

<!-- Wrapper -->
<div class="profile-wrapper">
    <div class="profile-container">
        <h2>Update Your Profile</h2>

        <div class="profile-content">
            <!-- Profile Picture Section -->
            <div class="profile-picture">
                <c:set var="pic" value="${sessionScope.user.profilePic}" />
                <img src="${pageContext.request.contextPath}/images/${empty pic ? 'user.png' : pic}" alt="" class="propic">
            </div>

            <!-- Update Form Section -->
            <div class="profile-details">
                <form action="userUpdateServlet" method="post" enctype="multipart/form-data">

                    <!-- Hidden Fields -->
                    <input type="hidden" name="id" value="${sessionScope.user.id}" />
                    <input type="hidden" name="existingProfilePic" value="${sessionScope.user.profilePic}" />

                    <!-- Profile Picture Upload -->
                    <label for="profilePic"><i class="fas fa-image"></i> Profile Picture:</label>
                    <input type="file" name="profilePic" accept="image/*"><br>

                    <!-- Full Name -->
                    <label for="name"><i class="fas fa-user"></i> Full Name:</label>
                    <input type="text" id="name" name="name" value="${sessionScope.user.name}" required><br>

                    <!-- Email -->
                    <label for="email"><i class="fas fa-envelope"></i> Email:</label>
                    <input type="email" id="email" name="email" value="${sessionScope.user.email}" required><br>

                    <!-- Telephone -->
                    <label for="telephone"><i class="fas fa-phone"></i> Telephone:</label>
                    <input type="tel" id="telephone" name="telephone" value="${sessionScope.user.telephone}" pattern="\d{10}" maxlength="10" required><br>

                    <!-- Address -->
                    <label for="address"><i class="fas fa-home"></i> Address:</label>
                    <textarea id="address" name="address" rows="3" required>${sessionScope.user.address}</textarea><br>

                    <!-- Action Buttons -->
                    <div class="action-buttons">
                        <input type="submit" name="action" value="Update Profile Picture">
                        <input type="submit" name="action" value="Save Changes">
                    </div>
                </form>
            </div>
        </div>
    </div>
</div>



</body>
</html>
