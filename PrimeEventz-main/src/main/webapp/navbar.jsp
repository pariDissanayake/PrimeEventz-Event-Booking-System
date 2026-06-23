<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!-- navbar.jsp -->

<head>
    <link rel="stylesheet" href="styles/navbarStyle.css">
</head>

<div class="navbar">
    <!-- Logo -->
    <div class="logo">
        <img src="images/PRIMEEVENTZ(2).png" alt="PrimeEventz Logo" class="logo-img">
    </div>

    <!-- Navigation Links -->
    <div class="links">
        <a href="welcome.jsp">Home</a>
        
        <c:if test="${not empty sessionScope.user && sessionScope.user.roletype == 'user'}">
            <a href="about.jsp">About Us</a>
        </c:if>
        <c:if test="${not empty sessionScope.user && sessionScope.user.roletype == 'admin'}">
            <a href="getAllPayServlet">Payments</a>
        </c:if>
        
        <a href="ReadWeddingsServlet">Weddings</a>
       
        <c:if test="${not empty sessionScope.user && sessionScope.user.roletype == 'user'}">
            <a href=event.jsp>Events</a>
        </c:if>
        <c:if test="${not empty sessionScope.user && sessionScope.user.roletype == 'user'}">
            <a href=equipmentDisplayUserServlet>Equipment Rental</a>
        </c:if>
        <c:if test="${not empty sessionScope.user && sessionScope.user.roletype == 'admin'}">
            <a href=servicegetallServlet>Current Service providers</a>
        </c:if>
        
            <a href="portfolio.jsp">Portfolio</a>
        
        <c:if test="${not empty sessionScope.user && sessionScope.user.roletype == 'admin'}">
            <a href="getallweddingServlet">Current packages</a>
        </c:if>
         <c:if test="${not empty sessionScope.user && sessionScope.user.roletype == 'user'}">
            <a href="contactus.jsp">Contact Us</a>
        </c:if>
        <c:if test="${not empty sessionScope.user && sessionScope.user.roletype == 'admin'}">
            <a href="GetAllServlet">Approve Bookings</a>
        </c:if>
        <c:if test="${not empty sessionScope.user && sessionScope.user.roletype == 'user'}">
            <a href="servicedisplayalluser">Service providers</a>
        </c:if>

        <!-- Admin Dashboard Link -->
        <c:if test="${not empty sessionScope.user && sessionScope.user.roletype == 'admin'}">
            <a href="adminDashboard.jsp">Admin Dashboard</a>
        </c:if>
        <c:if test="${not empty sessionScope.user && sessionScope.user.roletype == 'user'}">
    		<a href="UserBookingsServlet?user_id=${sessionScope.user.id}">Your bookings</a>
		</c:if>
   	 </div>

    <!-- Profile Section -->
    <div class="profile">
        <img src="images/user.png" alt="User Avatar" class="avatar">

        <c:choose>
            <c:when test="${not empty sessionScope.user}">
                <a href="profile.jsp">Hi, ${sessionScope.user.name}</a> |
                <a href="logout.jsp">Logout</a>
            </c:when>
            <c:otherwise>
                <a href="userLogin.jsp">Sign In</a>
            </c:otherwise>
        </c:choose>
    </div>

    <!-- Hamburger Menu (Mobile View) -->
    <div class="hamburger-menu" onclick="toggleMenu()">
        &#9776;
    </div>
</div>

<hr>

<script>
    function toggleMenu() {
        const links = document.querySelector('.links');
        links.classList.toggle('active');
    }
</script>
