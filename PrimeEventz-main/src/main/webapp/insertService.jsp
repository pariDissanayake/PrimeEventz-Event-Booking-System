<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Service Provider Registration - PrimeEventz</title>
    <link rel="stylesheet" href="styles/insertServiceStyles.css">
</head>
<body>
	<jsp:include page="navbar.jsp" />
    <div class="form-container">
    <!-- This form collects user details and sends them to 'serviceInsertservlet' for processing. -->
        <form action="serviceInsertservlet" method="post">
            <h2>Service Provider Registration</h2>

            <label for="FullName">Full Name:</label>
            <input type="text" id="FullName" name="FullName" required placeholder="Enter your full name">

            <label for="Email">Email:</label>
            <input type="email" id="Email" name="Email" required placeholder="Enter your email address">

            <label for="Address">Address:</label>
            <input type="text" id="Address" name="Address" required placeholder="Enter your address">

            <label for="PhoneNumber">Phone Number:</label>
            <input type="tel" id="PhoneNumber" name="PhoneNumber" required placeholder="Enter your contact number">

            <label for="Password">Password:</label>
            <input type="password" id="Password" name="Password" required placeholder="Create a password">

            <label for="ServiceCategory">Service Category:</label>
            <select id="ServiceCategory" name="ServiceCategory" required>
                <option value="">Select a category</option>
                <option value="Catering">Catering</option>
                <option value="Decoration">Decoration</option>
                <option value="Photography">Photography</option>
                <option value="VenueBooking">Venue Booking</option>
                <option value="Music">Music</option>
                <option value="Security">Security</option>
                <option value="Transportation">Transportation</option>
            </select>

            <label for="ServiceDetails">Service Details:</label>
            <textarea id="ServiceDetails" name="ServiceDetails" rows="4" placeholder="Describe your services" required></textarea>

            <label for="CreatedAt">Created At:</label>
            <input type="date" id="CreatedAt" name="CreatedAt" required>

            <label for="UpdatedAt">Updated At:</label>
            <input type="date" id="UpdatedAt" name="UpdatedAt" required>

            <label for="IsAvailable">Account Status:</label>
            <select id="IsAvailable" name="IsAvailable" required>
                <option value="">Select a status</option>
                <option value="Available">Available</option>
                <option value="NotAvailable">Not Available</option>
            </select>

            <input type="submit" value="Register">
        </form>
    </div>
</body>
</html>