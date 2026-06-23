<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="PrimeEventzPKG.equipmentModel" %>
<%
    equipmentModel eq = (equipmentModel) request.getAttribute("equipment");
%>
<!DOCTYPE html>
<html>

<head>
    <meta charset="UTF-8">
    <title>Update Equipment</title>
    <link rel="stylesheet" type="text/css" href="equipmentUpdate.css">
</head>

<body>
	<form action="equipmentUpdateServlet" method="post" enctype="multipart/form-data">
    <input type="hidden" name="id" value="<%= eq.getId() %>">
    
    Name: <input type="text" name="name" value="<%= eq.getName() %>"><br>
    
    Category: <input type="text" name="category" value="<%= eq.getCategory() %>"><br>
    
    Price Per Day: <input type="text" name="pricePerDay" value="<%= eq.getPricePerDay() %>"><br>
    
    Description: <textarea name="description"><%= eq.getDescription() %></textarea><br>
    
    Existing Image: <img src="images/<%= eq.getImage() %>" width="100"><br>
    
    Change Image: <input type="file" name="image"><br>
    <input type="hidden" name="existingImage" value="<%= eq.getImage() %>">
    
    <input type="submit" value="Update Equipment">
</form>
</body>
</html>