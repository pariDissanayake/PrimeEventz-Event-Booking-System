<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>All Service Providers - PrimeEventz</title>
    <link rel="stylesheet" href="styles/serviceproviderlisting.css">
</head>
<body>
    <jsp:include page="navbar.jsp" />

    <h2>Service Providers</h2>

   <%
   // Create a Random object to generate random numbers
    java.util.Random rand = new java.util.Random();
%>

<div class="card-container">
    <c:forEach var="All_Providers" items="${AllServiceProviders}">
        <%
     // Generate a random image index (1 to 12) for assigning a unique image
            int randomImageIndex = 1 + rand.nextInt(12); // 1 to 3
        %>
        <div class="card">
            <div class="card-img" style="background-image: url('images/service/<%= randomImageIndex %>.jpg');"></div>
            <h3>${All_Providers.fullName}</h3>
            <div class="detail"><strong>Email:</strong> ${All_Providers.email}</div>
            <div class="detail"><strong>Phone:</strong> ${All_Providers.phoneNumber}</div>
            <div class="detail"><strong>Category:</strong> ${All_Providers.serviceCategory}</div>
            <div class="detail"><strong>Details:</strong> ${All_Providers.serviceDetails}</div>
            <div class="location"><strong>Status:</strong> ${All_Providers.isAvailable}</div>
        </div>
    </c:forEach>
</div>


</body>

</html>
