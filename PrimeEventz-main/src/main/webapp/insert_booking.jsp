<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
	<link rel="stylesheet" type="text/css" href="styles/insertbooking.css">
<meta charset="UTF-8">
<title>Event Booking</title>
</head>
	<body>
		<jsp:include page="navbar.jsp" />
		<div class="center-form-container">
		
	<!-- Booking form that sends data to InsertServlet using POST -->
    <form class="centered-form" action="InsertServlet" method="post">
        <div class="form-title">EVENT BOOKING FORM</div>
        <input type="hidden" name="user_id" value="${sessionScope.user.id}" />

        <label for="event_type">Event Type:</label>
        <select id="event_type" name="event_type" required>
            <option value="">--Select Event Type--</option>
            <option value="Birthday">Birthday</option>
            <option value="Conference">Conference</option>
            <option value="Festival">Festival</option>
            <option value="Other">Other</option>
        </select>

        <label for="venue">Venue:</label>
        <select id="venue" name="venue" required>
            <option value="">--Select Venue--</option>
            <option value="Indoor">Indoor</option>
            <option value="Outdoor">Outdoor</option>
            <option value="Other">Other</option>
        </select>

        <label for="no_of_guests">Number of Guests:</label>
        <input type="number" id="no_of_guests" name="no_of_guests" min="0" max="2000"required>

        <label for="requested_date">Requested Date:</label>
        <input type="date" id="requested_date" name="requested_date" required>

        <label for="requested_time">Requested Time:</label>
        <input type="time" id="requested_time" name="requested_time" required>

        <label for="budget_range">Budget Range:</label>
        <select id="budget_range" name="budget_range" required>
            <option value="">--Select Budget--</option>
            <option value="Below 10000">Below 10000</option>
            <option value="10000 - 50000">10000 - 50000</option>
            <option value="50000 - 100000">50000 - 100000</option>
            <option value="Above 100000">Above 100000</option>
        </select>

        <label for="special_requests">Special Requests:</label>
        <textarea id="special_requests" name="special_requests" rows="4"></textarea>

        <label for="payment_status">Payment Status:</label>
        <input type="text" id="payment_status" name="payment_status" value="Pending" readonly>

        <label for="booking_date">Booking Date:</label>
        <input type="date" id="booking_date" name="booking_date" required>

        <label for="services">Services:</label>
        <div>
            <input type="checkbox" name="services" value="Catering"> Catering<br>
            <input type="checkbox" name="services" value="Decoration"> Decoration<br>
            <input type="checkbox" name="services" value="Photography"> Photography<br>
            <input type="checkbox" name="services" value="Music"> Music<br>
            <input type="checkbox" name="services" value="Lighting"> Lighting<br>
        </div><br>
        <input class="submit-btn" type="submit" value="Book Event">
    </form>
</div>

</body>
</html>