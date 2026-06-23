<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Update Booking</title>
    <link rel="stylesheet" type="text/css" href="styles/updateBooking.css">
</head>
<body>
    <jsp:include page="navbar.jsp" />

    <%
 		// Retrieve form values from request parameters
        int booking_id = Integer.parseInt(request.getParameter("booking_id"));
        int user_id = Integer.parseInt(request.getParameter("user_id"));
        String event_type = request.getParameter("event_type");
        String venue = request.getParameter("venue");
        int no_of_guests = Integer.parseInt(request.getParameter("no_of_guests"));
        String requested_date = request.getParameter("requested_date");
        String requested_time = request.getParameter("requested_time");
        String budget_range = request.getParameter("budget_range");
        String special_requests = request.getParameter("special_requests");
        String payment_status = request.getParameter("payment_status");
        String booking_date = request.getParameter("booking_date");
        String[] servicesArray = request.getParameterValues("services");
        String services = String.join(", ", servicesArray);
    %>

    <div class="center-form-container">
    <form class="centered-form" action="UpdateServlet" method="post">
        <div class="form-title">UPDATE BOOKING</div>

        <input type="hidden" name="booking_id" value="<%=booking_id%>">

        
	
	<input type="hidden" name="user_id" value="<%= user_id %>">

        <label for="event_type">Event Type:</label>
        <select id="event_type" name="event_type" required>
            <option value="<%=event_type%>"><%=event_type%></option>
            <option value="Wedding">Wedding</option>
            <option value="Birthday">Birthday</option>
            <option value="Conference">Conference</option>
            <option value="Festival">Festival</option>
            <option value="Other">Other</option>
        </select>

        <label for="venue">Venue:</label>
        <select id="venue" name="venue" required>
            <option value="<%=venue%>"><%=venue%></option>
            <option value="Indoor">Indoor</option>
            <option value="Outdoor">Outdoor</option>
            <option value="Other">Other</option>
        </select>

        <label for="no_of_guests">Number of Guests:</label>
        <input type="number" id="no_of_guests" name="no_of_guests" value="<%=no_of_guests%>" min="0" max="2000"required>

        <label for="requested_date">Requested Date:</label>
        <input type="date" id="requested_date" name="requested_date" value="<%=requested_date%>" required>

        <label for="requested_time">Requested Time:</label>
        <input type="time" id="requested_time" name="requested_time" value="<%=requested_time%>" required>

        <label for="budget_range">Budget Range:</label>
        <select id="budget_range" name="budget_range" required>
            <option value="<%=budget_range%>"><%=budget_range%></option>
            <option value="Below 10000">Below 10000</option>
            <option value="10000 - 50000">10000 - 50000</option>
            <option value="50000 - 100000">50000 - 100000</option>
            <option value="Above 100000">Above 100000</option>
        </select>

        <label for="special_requests">Special Requests:</label>
        <textarea id="special_requests" name="special_requests" rows="4"><%=special_requests%></textarea>

        <label for="payment_status">Payment Status:</label>
        <input type="text" id="payment_status" name="payment_status" value="<%=payment_status%>" readonly>

        <label for="booking_date">Booking Date:</label>
        <input type="date" id="booking_date" name="booking_date" value="<%=booking_date%>" required>

        <%
            String[] selectedServices = services != null ? services.split(",\\s*") : new String[0];
            java.util.List<String> serviceList = java.util.Arrays.asList(selectedServices);
        %>

        <label for="services">Services:</label>
        <div>
            <input type="checkbox" name="services" value="Catering" <%= serviceList.contains("Catering") ? "checked" : "" %>> Catering<br>
            <input type="checkbox" name="services" value="Decoration" <%= serviceList.contains("Decoration") ? "checked" : "" %>> Decoration<br>
            <input type="checkbox" name="services" value="Photography" <%= serviceList.contains("Photography") ? "checked" : "" %>> Photography<br>
            <input type="checkbox" name="services" value="Music" <%= serviceList.contains("Music") ? "checked" : "" %>> Music<br>
            <input type="checkbox" name="services" value="Lighting" <%= serviceList.contains("Lighting") ? "checked" : "" %>> Lighting
        </div>

        <input class="submit-btn" type="submit" value="Update Event">
    </form>
    </div>
</body>
</html>