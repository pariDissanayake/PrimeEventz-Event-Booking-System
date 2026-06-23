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
    <title>Available Equipment for Rent</title>
    <link rel="stylesheet" href="styles/equipmentDisplay.css">
</head>
<body>

<jsp:include page="navbar.jsp" />

<div class="equipment-display-container">
    <h2>Available Equipment for Rent</h2>

    <c:if test="${not empty equipmentList}">
        <div class="equipment-grid">
            <c:forEach var="equipment" items="${equipmentList}">
                <div class="equipment-card">
                    <div class="equipment-img-container">
                        <img src="images/${equipment.image != null ? equipment.image : 'default.jpg'}" 
                             alt="${equipment.name}" 
                             class="equipment-img" />
                    </div>

                    <div class="equipment-info">
                        <h3>${equipment.name}</h3>
                        <p><strong>Price per day:</strong> ${equipment.pricePerDay}</p>
                        <p><strong>Description:</strong> ${equipment.description}</p>

                        
                    </div>
                </div>
            </c:forEach>
        </div>
    </c:if>
</div>

	<c:if test="${empty equipmentList}">
  	  <p class="no-equipment">No equipment available at the moment.</p>
	</c:if>

</body>
</html>
