<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="styles/updateServiceStyles.css">

</head>
<body>
 <jsp:include page="navbar.jsp" />
<%

// Collect the service provider's details from the request parameters

String ProviderId = request.getParameter("ProviderId");
String FullName = request.getParameter("FullName");
String Email =request.getParameter("Email");
String Address=request.getParameter("Address");
String PhoneNumber=request.getParameter("PhoneNumber");
String Password=request.getParameter("Password");
String ServiceCategory=request.getParameter("ServiceCategory");
String ServiceDetails=request.getParameter("ServiceDetails");
String CreatedAt=request.getParameter("CreatedAt");
String UpdatedAt=request.getParameter("UpdatedAt");
String IsAvailable=request.getParameter("IsAvailable");


%>
<form action = "serviceUpdateServlet" method = "post">
    
      <label for="ProviderId"></label>
      <br>
      <input type="number" id="ProviderId" name="ProviderId" value ="<%=ProviderId%>" readonly>
      <br>
      <br>
    
      <label for="FullName">Full Name:</label>
      <br>
      <input type="text" id="FullName" name="FullName" value ="<%=FullName%>">
      <br>
      <br>
      
      <label for="Email">Email:</label>
      <br>
      <input type="email" id="Email" name="Email" value ="<%=Email%>">
      <br>
      <br>
      
      <label for="Address">Address:</label>
      <br>
      <input type="text" id="Address" name="Address" value ="<%=Address%>">
      <br>
      <br>
      
      <label for="PhoneNumber">Phone Number:</label>
      <br>
      <input type="tel" id="PhoneNumber" name="PhoneNumber" value ="<%=PhoneNumber%>">
      <br>
      <br>
      
      <label for="Password">Password:</label>
      <br>
      <input type="password" id="Password" name="Password" value ="<%=Password%>">
      <br>
      <br>
      
      <label for="ServiceCategory">Service Category:</label>
      <br>
      <select id="ServiceCategory" name=ServiceCategory >
        <option value ="<%=ServiceCategory%>"><%=ServiceCategory%></option>
        <option value="Catering">Catering</option>
        <option value="Decoration">Decoration</option>
        <option value="Photography">Photography</option>
        <option value="VenueBooking">VenueBooking</option>
        <option value="Music">Music</option>
        <option value="Security">"Security"</option>
        <option value="Transportation">Transportation</option>
      </select>
      <br>
      <br>
      
      <label for="ServiceDetails">Service Details:</label>
      <br>
      <textarea id="ServiceDetails" name="ServiceDetails" value="<%=ServiceDetails%>" rows="4"><%=ServiceDetails%></textarea>
      <br>
      <br>
      
      <label for="CreatedAt">Created At:</label>
      <br>
      <input type="date" id="CreatedAt" name="CreatedAt" value ="<%=CreatedAt%>">
      <br>
      <br>
      
      <label for="UpdatedAt">Updated At:</label>
      <br>
      <input type="date" id="UpdatedAt" name="UpdatedAt" value ="<%=UpdatedAt%>">
      <br>
      <br>
      
        
      <label for="IsAvailable">Account Status:</label>
      <br>
      <select id="IsAvailable" name=IsAvailable  >
        <option value ="<%=IsAvailable%>"><%=IsAvailable%></option>
        <option value="Available">Available</option>
        <option value="NotAvailable">NotAvailable</option>
      </select>
      <br>
      <br>
      
      
      <button type="submit">Update</button>
    
     </form>


</body>
</html>