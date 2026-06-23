<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
		<h2>Booking Table</h2>
	<table>
	<!-- Form to get bookings of a specific user -->
	<form action ="UserBookingsServlet"  method="post">
	
	<!-- Send the user ID to the servlet -->
		<input type="hidden" name="user_id" value="${sessionScope.user.id}" />
		<button type="Submit" name="Submit" >Submit</button>
	</form>
	
	<!-- Form to get all bookings (for admin or full list) -->
	<form action ="GetAllServlet"  method="post">
		<button type="Submit" name="Submit" >Submit</button>
	</form>
	
	</table>	
</body>
</html>