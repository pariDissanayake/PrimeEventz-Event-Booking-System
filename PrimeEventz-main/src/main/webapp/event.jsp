<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Event Page</title>
    <link rel="stylesheet" type="text/css" href="styles/event.css">
</head>
<body>
<jsp:include page="navbar.jsp" />


<div class="slideshow-container">
    <div class="slide" style="background-image: url('images/pirith1.jpg');">
        <div class="overlay-content">
            <div class="description">Pirith Ceremony <br> A Spiritual Evening of Blessings and Chanting</div>
            <a href="insert_booking.jsp" class="book-button">Book Now</a>
        </div>
    </div>
    <div class="slide" style="background-image: url('images/show4.jpg');">
        <div class="overlay-content">
            <div class="description">Music Night <br> An Unforgettable Evening of Rhythm and Vibes</div>
            <a href="insert_booking.jsp" class="book-button">Book Now</a>
        </div>
    </div>
    <div class="slide" style="background-image: url('images/show5.jpg');">
        <div class="overlay-content">
            <div class="description">Music Night <br> An Unforgettable Evening of Rhythm and Vibes</div>
            <a href="insert_booking.jsp" class="book-button">Book Now</a>
        </div>
    </div>
    <div class="slide" style="background-image: url('images/pirith3.jpg');">
        <div class="overlay-content">
            <div class="description">Pirith Ceremony <br> A Spiritual Evening of Blessings and Chanting</div>
            <a href="insert_booking.jsp" class="book-button">Book Now</a>
        </div>
    </div>
    <div class="slide" style="background-image: url('images/show.jpg');">
        <div class="overlay-content">
            <div class="description">Music Night <br> An Unforgettable Evening of Rhythm and Vibes</div>
            <a href="insert_booking.jsp" class="book-button">Book Now</a>
        </div>
    </div>
    <div class="slide" style="background-image: url('images/show2.jpg');">
        <div class="overlay-content">
            <div class="description">Music Night <br> An Unforgettable Evening of Rhythm and Vibes</div>
            <a href="insert_booking.jsp" class="book-button">Book Now</a>
        </div>
    </div>
    <div class="slide" style="background-image: url('images/pirith2.jpg');">
        <div class="overlay-content">
            <div class="description">Pirith Ceremony <br> A Spiritual Evening of Blessings and Chanting</div>
            <a href="insert_booking.jsp" class="book-button">Book Now</a>
        </div>
    </div>
    <div class="slide" style="background-image: url('images/show3.jpg');">
        <div class="overlay-content">
            <div class="description">Music Night <br> An Unforgettable Evening of Rhythm and Vibes</div>
            <a href="insert_booking.jsp" class="book-button">Book Now</a>
        </div>
    </div>

</div>


<script>
    let slideIndex = 0;
    const slides = document.getElementsByClassName("slide");

    function showSlides() {
        for (let i = 0; i < slides.length; i++) {
            slides[i].classList.remove("active");
        }

        slides[slideIndex].classList.add("active");

        slideIndex = (slideIndex + 1) % slides.length;

        setTimeout(showSlides, 5000); // Slide every 5 seconds
    }

    // Start the slideshow
    showSlides();
</script>


	

</body>
</html>
