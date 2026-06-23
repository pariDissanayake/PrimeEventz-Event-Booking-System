<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="PrimeEventzPKG.equipmentController" %>
<%@ page import="PrimeEventzPKG.equipmentModel" %>

<%
    String equipmentId = request.getParameter("id");
    equipmentModel equipment = equipmentController.getEquipmentById(Integer.parseInt(equipmentId));
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Update Equipment</title>
    <link rel="stylesheet" type="text/css" href="styles/updateEquipment.css">
    
</head>
<body>
<jsp:include page="navbar.jsp" />
    <h2>Update Equipment</h2>
<form action="equipmentUpdateServlet" method="post" enctype="multipart/form-data">
    <input type="hidden" name="id" value="<%= equipment.getId() %>">
    <input type="hidden" name="existingImage" value="<%= equipment.getImage() %>" />

    <label for="name">Name:</label>
    <input type="text" name="name" value="<%= equipment.getName() %>" /><br>

    <label for="category">Category:</label>
    <input type="text" name="category" value="<%= equipment.getCategory() %>" /><br>

    <label for="pricePerDay">Price Per Day (LKR):</label>
    <input type="text" name="pricePerDay" value="<%= equipment.getPricePerDay() %>" /><br>

    <label for="description">Description:</label>
    <textarea name="description"><%= equipment.getDescription() %></textarea><br>

    <label for="image">Image:</label>
    <input type="file" name="image" /><br>

    <button type="submit">Update Equipment</button>
</form>

</body>
</html>
