<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%
	// Get the user object from session
	
    PrimeEventzPKG.userModel user = (PrimeEventzPKG.userModel) session.getAttribute("user");

	//If no user is logged in, redirect to login page
    if (user == null) {
        response.sendRedirect("userLogin.jsp");
        return;
    }
%>


<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Profile</title>
    <link rel="stylesheet" href="styles/profile.css">
    <!-- Font Awesome CDN -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
</head>


<body>
		<!--extra session check-->
		<c:if test="${empty sessionScope.user}">
    		<c:redirect url="userLogin.jsp" />
		</c:if>

		<jsp:include page="navbar.jsp" />


  
    <div class="profile-wrapper">
        <div class="profile-container">
            <h2>User Profile</h2>
            <div class="profile-content">
            	<!-- Get profile picture or fallback to default -->
                <div class="profile-picture">
                
                    <c:set var="pic" value="${sessionScope.user.profilePic}" />
                    <img src="${pageContext.request.contextPath}/images/${empty pic ? 'default-avatar.jpg' : pic}" alt="" class="propic">
                    
                </div>
                
                <div class="profile-details">
                
                    <p><strong><i class="fas fa-user"></i> Full Name:</strong> ${sessionScope.user.name}</p>
                    <p><strong><i class="fas fa-envelope"></i> Email:</strong> ${sessionScope.user.email}</p>
                    <p><strong><i class="fas fa-phone"></i> Telephone:</strong> ${sessionScope.user.telephone}</p>
                    <p><strong><i class="fas fa-home"></i> Address:</strong> ${sessionScope.user.address}</p>

                    <div class="action-buttons">
                    
                        <form action="userUpdate.jsp" method="get">
                        	<input type="hidden" name="user_id" value="${sessionScope.user.id}" />
                            <input type="submit" value="Update Profile">
                        </form>
                       
                        <form action="userDeleteServlet" method="post">
                            <input type="hidden" name="id" value="${sessionScope.user.id}" />
                            <input type="submit" value="Delete Account" class="delete-btn" onclick="return confirm('Are you sure you want to delete your account?');" />
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>


</body>

</html>
