<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="styles/bookingdisplay.css">
<script>
function confirmDelete() {
    return confirm("Are you sure you want to delete this booking?");
}
</script>

</head>
<body>
	<jsp:include page="navbar.jsp" />
	<h2>Booking Table</h2>
	<!-- Table to display relevant booking details from one user -->
	<table>
	<tr>
		
		<th>Event Type </th>
		<th>Venue </th>
		<th>Guest Count </th>
		<th>Requested Date </th>
		<th>Requested Time </th>
		<th>Budget Range </th>
		<th>Special Requests </th>
		<th>Payment Status </th>
		<th>Booking Date </th>
		<th>Services </th>
		<th>Action </th>
		
	</tr>
	<!-- Loop through each booking in the list '-->
	<c:forEach var ="booking" items = "${userBookings}">
	<tr>
		
		<td>${booking.event_type} </td>
		<td>${booking.venue} </td>
		<td>${booking.no_of_guests} </td>
		<td>${booking.requested_date} </td>
		<td>${booking.requested_time} </td>
		<td>${booking.budget_range} </td>
		<td>${booking.special_requests} </td>
		<td>${booking.payment_status} </td>
		<td>${booking.booking_date} </td>
		<td>${booking.services} 
		
		<td>
		<!-- link to update the selected booking  -->
			<a href = "update.jsp?booking_id=${booking.booking_id}&user_id=${booking.user_id}&event_type=${booking.event_type}&venue=${booking.venue}&no_of_guests=${booking.no_of_guests}&requested_date=${booking.requested_date}&requested_time=${booking.requested_time}&budget_range=${booking.budget_range}&special_requests=${booking.special_requests}&payment_status=${booking.payment_status}&booking_date=${booking.booking_date}&services=${booking.services}">
				<button id="update-btn">Update</button>
				</a>
				
				<!-- Delete form that selected booking -->
				<form action="DeleteServlet" method="post" onsubmit="return confirmDelete();">
				<input type="hidden" name="booking_id" value="${booking.booking_id}" />
				<input type="hidden" name="user_id" value="${booking.user_id}" />
					<button id="delete-btn">Delete</button>
				</form>
				
				<!-- Pay form, submits-->
				<form action="payInsert.jsp" method="post" style="display:inline;">
   				 <input type="hidden" name="booking_id" value="${booking.booking_id}" />
  				  <input type="hidden" name="user_id" value="${booking.user_id}" />
    			<button type="submit" id="pay-btn">Pay</button>
</form>
				
		</td>	
		
	</tr>
	</c:forEach>
	</table>
</body>
</html>