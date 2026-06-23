<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%
    PrimeEventzPKG.userModel user = (PrimeEventzPKG.userModel) session.getAttribute("user");
    if (user == null || !"admin".equalsIgnoreCase(user.getRoletype())) {
        response.sendRedirect("userLogin.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Equipments</title>
    <link rel="stylesheet" href="styles/equipmentAdd.css">
</head>


<body>
	<jsp:include page="navbar.jsp" />
	
    <div class="center-form-container">
        
        <form action="equipmentCreateServlet" method="post" enctype="multipart/form-data" class="centered-form">
       		<h2 class="form-title">Add New Equipment</h2>
           	 <label for="name">Equipment Name:</label>
            	<input type="text" id="name" name="name" required>

            <label for="category">Category:</label>
          	  <select id="category" name="category" required>
               	<option value="Sound Systems">Sound Systems</option>
               	<option value="Lighting">Lighting</option>
                <option value="Decorations">Decorations</option>
                <option value="Others">Others</option>
          	  </select>

            <label for="pricePerDay">Rental Price Per Day (LKR):</label>
           	 <input type="number" step="100.00" id="pricePerDay" name="pricePerDay" required>

            <label for="description">Description:</label>
           	 <textarea id="description" name="description" rows="4" required></textarea>

            <label for="image">Upload Image:</label>
           	 <input type="file" id="image" name="image" accept="image/*" required>

            <input type="submit" value="Add Equipment" class="submit-btn">
        </form>
    </div>
</body>
</html>
