<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin - Booking Requests</title>
<link rel="stylesheet" type="text/css" href="styles/AdminDisplay.css">
</head>
<body>
    <jsp:include page="navbar.jsp" />
    
    <h2>Booking Requests</h2>
    
    <div class="card-container">
    <!-- Loop through each booking in the list 'allBookings' -->
        <c:forEach var="booking" items="${allBookings}">
            <div class="booking-card">
                <p><span>Booking ID:</span> ${booking.booking_id}</p>
                <p><span>User ID:</span> ${booking.user_id}</p>
                <p><span>Event Type:</span> ${booking.event_type}</p>
                <p><span>Venue:</span> ${booking.venue}</p>
                <p><span>Guest Count:</span> ${booking.no_of_guests}</p>
                <p><span>Requested Date:</span> ${booking.requested_date}</p>
                <p><span>Requested Time:</span> ${booking.requested_time}</p>
                <p><span>Budget Range:</span> ${booking.budget_range}</p>
                <p><span>Special Requests:</span> ${booking.special_requests}</p>
                <p><span>Payment Status:</span> ${booking.payment_status}</p>
                <p><span>Booking Date:</span> ${booking.booking_date}</p>
                <p><span>Services:</span> ${booking.services}</p>

                <div class="card-buttons">
                    
                    <form action="DeleteServlet" method="post" style="display:inline;">
                    	<!-- Pass booking_id and a user_id (set as 0 for admin action) -->
                        <input type="hidden" name="booking_id" value="${booking.booking_id}" />
                        <input type="hidden" name="user_id" value="0" />
                        <button class="delete-btn">Approve & Delete</button>
                    </form>
                </div>
            </div>
        </c:forEach>
    </div>

</body>
</html>