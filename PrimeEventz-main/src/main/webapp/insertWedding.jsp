<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert Packages (MH)</title>
<link rel="stylesheet" type="text/css" href="styles/insertWeddings.css">

</head>
<body>
<jsp:include page="navbar.jsp" />
<h2>Enter Wedding Package Details</h2>
	<form action="insertWeddingServlet" method="post">
    <table>
        <tr>
            <td>Package Name:</td>
            <td><input type="text" name="package_name" required></td>
        </tr>
        <tr>
            <td>Price:</td>
            <td><input type="number" name="price" required></td>
        </tr>
        <tr>
            <td>Services:</td>
            <td><textarea id="services" name="services" required></textarea></td>
        </tr>
        <tr>
            <td>Guest Capacity:</td>
            <td><input type="number" name="guest_capacity" required></td>
        </tr>
        <tr>
            <td>Locations:</td>
            <td><input type="text" name="locations" required></td>
        </tr>
    </table>
    <br/>
    <button type="submit">Submit</button>
</form>

</body>
</html>
