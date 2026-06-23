<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
    <%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Current packages</title>
<link rel="stylesheet" type="text/css" href="styles/displayallpackages.css">

</head>
<body>
<jsp:include page="navbar.jsp" />
<h2>Current packages</h2>
<table>
	<tr>
		<th>ID</th>
		<th>Package Name</th>
		<th>Price</th>
		<th>Services</th>
		<th>Guest Capacity</th>
		<th>Locations</th>
		<th>Action</th>
	</tr>
	<c:forEach var="event" items="${allEvents }">
	<tr>
		<td>${event.id}</td>
		<td>${event.package_name}</td>
		<td><fmt:formatNumber value="${event.price}" type="number" maxFractionDigits="2" /></td>
		<td>${event.services}</td>
		<td>${event.guest_capacity}</td>
		<td>${event.locations}</td>
		<td>
		
		<a href="UpdateWeddings.jsp?id=${event.id}&package_name=${event.package_name}&price=${event.price}&services=${event.services}&guest_capacity=${event.guest_capacity}&locations=${event.locations}">
		<button>Update</button>
		</a>
		
		<form action="DeleteWeddingServlet" method="post">
  			<input type="hidden" name="id" value="${event.id}" />
  			<button>Delete</button>
		</form>

	</tr>
	</c:forEach>	
</table>
</body>
</html>