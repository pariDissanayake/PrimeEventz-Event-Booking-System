<%@ page import="java.util.*, PrimeEventzPKG.WeddingModel" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<head>
    <title>All Wedding Packages</title>
	<link rel="stylesheet" type="text/css" href="styles/readWeddings.css">
	
</head>
<body>
	<jsp:include page="navbar.jsp" />
    <h2>Available Wedding Packages</h2>

    <%
        List<WeddingModel> details = (List<WeddingModel>) request.getAttribute("eventDetails");
        if (details != null && !details.isEmpty()) {
    %>
<div class="card-container">
<%
    for (WeddingModel ev : details) {
%>
    <div class="card" onclick="showMessage()">
        <div class="card-img"></div>
        <h3><%= ev.getPackage_name() %></h3>
        <div class="price">$<%= ev.getPrice() %></div>
        <div class="detail"><strong>Services:</strong> <%= ev.getServices() %></div>
        <div class="detail"><strong>Guest Capacity:</strong> <%= ev.getGuest_capacity() %></div>
        <div class="location"><strong>Location:</strong> <%= ev.getLocations() %></div>
    </div>
<%
    }
%>
</div>


    <%
        } else {
    %>
        <p class="no-packages">No wedding packages available.</p>

    <%
        }
    %>
<script>
function showMessage() {
    alert("Want to know more about this package?\n📞 Call us at: +94 756969895");
}
</script>
</body>
</html>
