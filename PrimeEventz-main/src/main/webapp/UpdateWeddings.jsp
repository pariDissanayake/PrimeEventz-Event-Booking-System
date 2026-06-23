<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Update Wedding Package</title>
    <link rel="stylesheet" href="styles/updateWedding.css">
</head>
<body>
<jsp:include page="navbar.jsp" />
<%
    String id = request.getParameter("id");
    String package_name = request.getParameter("package_name");
    double price = Double.parseDouble(request.getParameter("price"));
    String services = request.getParameter("services");
    int guest_capacity = Integer.parseInt(request.getParameter("guest_capacity"));
    String locations = request.getParameter("locations");
%>

<div class="center-form-container">
    <h2 class="form-title">Update Wedding Package</h2>

    <form action="updateWeddingServlet" method="post" class="centered-form">
        <label for="id">ID:</label>
		<input type="text" value="<%=id%>" disabled>
		<input type="hidden" name="id" value="<%=id%>">

        <label for="package_name">Package Name:</label>
        <input type="text" name="package_name" value="<%=package_name%>" required>

        <label for="price">Minimum Price:</label>
        <input type="number" name="price" value="<%=price%>" required>

        <label for="services">Services:</label>
        <textarea name="services" required><%=services%></textarea>

        <label for="guest_capacity">Guest Capacity:</label>
        <input type="number" name="guest_capacity" value="<%=guest_capacity%>" required>

        <label for="locations">Locations:</label>
        <input type="text" name="locations" value="<%=locations%>" required>

        <button type="submit" class="submit-btn">Submit</button>
    </form>
</div>

</body>
</html>
