<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%
    PrimeEventzPKG.userModel user = (PrimeEventzPKG.userModel) session.getAttribute("user");
    if (user == null || !"admin".equalsIgnoreCase(user.getRoletype())) {
        response.sendRedirect("userLogin.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard - PrimeEventz</title>
    <!-- Font Awesome CDN -->
	<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
    
    <link rel="stylesheet" href="styles/adminDashboard.css">


</head>
<body>

    <jsp:include page="navbar.jsp" />

    <div class="admin-dashboard-wrapper">
        <div class="admin-dashboard-container">
            <h2>Welcome Admin, ${sessionScope.user.name}</h2>
            <p>This is the admin dashboard. Here you can manage events, users, and more.</p>
            
            <div class="admin-buttons">
                <a href="equipmentGetAllServlet" class="admin-btn"><i class="fas fa-tools"></i>Add Equipment for Rent</a>
                <a href="insertWedding.jsp" class="admin-btn"><i class="fas fa-heart"></i>Add Wedding Package</a>
                <a href="insertService.jsp" class="admin-btn"><i class="fas fa-people-carry"></i>Register as Service provider</a>
            </div>
        </div>
    </div>

 
	
</body>
</html>
