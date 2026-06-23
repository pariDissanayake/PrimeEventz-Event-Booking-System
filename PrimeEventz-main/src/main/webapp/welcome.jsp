<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Welcome - PrimeEventz</title>
    <link rel="stylesheet" type="text/css" href="styles/welcome.css">
</head>
<body>

    <jsp:include page="navbar.jsp" />

    <div class="hero-slider">
    <div class="slide active" style="background-image: url('images/2.jpg');"></div>
    <div class="slide" style="background-image: url('images/3.jpg');"></div>
    <div class="slide" style="background-image: url('images/jeyansa/SHE_7323.jpg');"></div>
    <div class="slide" style="background-image: url('images/Mikael-first-birthday-party-Faiza-Inam-Sincerelyhumble-blog-6.jpg');"></div>
    <div class="slide" style="background-image: url('images/4.jpg');"></div>
    <div class="slide" style="background-image: url('images/5.jpg');"></div>
	<div class="slide" style="background-image: url('images/6.jpeg');"></div>
	<div class="slide" style="background-image: url('images/7.jpeg');"></div>
	<div class="slide" style="background-image: url('images/8.jpg');"></div>
    <div class="hero-overlay">
    	
        <div class="hero-content">
        	<img src="images/PRIMEEVENTZ(2).png" alt="PrimeEventz Logo" class="hero-logo">
            <h1>Welcome to <span>PrimeEventz</span></h1>
            <p>Your one-stop destination for unforgettable events, weddings, and experiences!</p>
        </div>
    </div>
</div>


    <div class="features-section">
        <h2>What We Offer</h2>
        <div class="features-grid">
            <div class="feature-card">
                <img src="images/weddingicon.png" alt="Wedding Services">
                <h3>Weddings</h3>
                <p>Elegant, timeless weddings tailored to your dreams. We handle every detail so you can focus on your big day.</p>
            </div>
            <div class="feature-card">
                <img src="images/eventicon.png" alt="Corporate Events">
                <h3>Corporate & Private Events</h3>
                <p>Professional event planning for conferences, parties, and personal celebrations. We make it seamless and stress-free.</p>
            </div>
            <div class="feature-card">
                <img src="images/equipmentrenal.png" alt="Equipment Rental">
                <h3>Equipment Rental</h3>
                <p>High-quality sound, lighting, and decoration equipment to elevate any event with style and reliability.</p>
            </div>
        </div>
    </div>

    <div class="cta-section">
        <h2>Let’s Create Something Amazing Together</h2>
        <p>Join thousands of happy clients who’ve trusted PrimeEventz for their most important occasions.</p>
        <a href="contactus.jsp" class="cta-button">Contact Us</a>
    </div>
	<script>
    let slides = document.querySelectorAll('.slide');
    let current = 0;

    function showSlide(index) {
        slides.forEach((slide, i) => {
            slide.classList.remove('active');
        });
        slides[index].classList.add('active');
    }

    function nextSlide() {
        current = (current + 1) % slides.length;
        showSlide(current);
    }

    setInterval(nextSlide, 4000); // Change slide every 4 seconds
</script>

   

</body>
</html>
