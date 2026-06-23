<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="PrimeEventzPKG.equipmentController" %>
<%@ page import="PrimeEventzPKG.equipmentModel" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>About Us - PrimeEventz</title>
    <link rel="stylesheet" href="styles/about.css">
</head>
<body>
    <jsp:include page="navbar.jsp" />

    <section class="about-hero">
        <div class="hero-text">
            <h1>About PrimeEventz</h1>
            <p>Your one-stop solution for seamless event experiences!</p>
        </div>
    </section>

    <section class="about-content">
        <div class="about-card">
            <h2>Who We Are</h2>
            <p>PrimeEventz is a passionate team of event enthusiasts dedicated to simplifying event planning. Whether you're organizing a concert, wedding, or corporate gathering, our platform empowers you to manage everything — from equipment rentals to booking coordination — in one place.</p>
        </div>

        <div class="about-card">
            <h2>Our Mission</h2>
            <p>To revolutionize the event management industry with technology-driven, user-friendly solutions that bring people together and create unforgettable experiences.</p>
        </div>

        <div class="about-card">
            <h2>What We Offer</h2>
            <ul>
                <li>Seamless event booking platform</li>
                <li>Reliable equipment rental system</li>
                <li>Admin and user dashboards</li>
                <li>Modern, responsive interface</li>
                <li>24/7 support and assistance</li>
            </ul>
        </div>
    </section>

   
</body>
</html>
