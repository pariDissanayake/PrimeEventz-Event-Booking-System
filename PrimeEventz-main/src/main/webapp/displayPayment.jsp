<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
    <%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Data</title>
<link rel="stylesheet" href="styles/readpayments.css">

</head>
<body>
<jsp:include page="navbar.jsp" />
<h2>Payment Table</h2>
<table>
	<tr>
		<th>Payment ID</th>
		<th>First Name</th>
		<th>Last Name</th>
		<th>E-mail</th>
		<th>Card Number</th>
		<th>Expiry Date</th>
		<th>CVV</th>
	</tr>
	<c:forEach var="payments" items="${allPayment }">
	<tr>
		<td>${payments.pid}</td>
		<td>${payments.first_name}</td>
		<td>${payments.last_name}</td>
		<td>${payments.email}</td>
		<td>${payments.cardNum}</td>
		<td>${payments.expiry_date}</td>
		<td>${payments.cvv}</td>
		

	</tr>
	</c:forEach>	
</table>
</body>
</html>