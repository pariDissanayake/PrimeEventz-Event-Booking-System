<%@ page language="java" contentType="text/html; charset=UTF-8"
 pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="navbar.jsp" />
<h2>Providers Display Table</h2>

<table>

    <tr>
   <th>ProviderId</th>
    <th>FullName</th>
    <th>Email</th>
    <th>Address</th>
    <th>PhoneNumber</th>
    <th>Password</th>
    <th>ServiceCategory</th>
    <th>ServiceDetails</th>
    <th>CreatedAt</th>
    <th>UpdatedAt</th>
    <th>IsAvailable</th>
    <th>Action</th>
    </tr>
    
    <c:forEach var="provider" items="${prodetails}">
    <tr>
       
       <td>${provider.getProviderId()}</td>
       <td>${provider.getFullName()}</td>
       <td>${provider.getEmail()}</td>
       <td>${provider.getAddress()}</td>
       <td>${provider.getPhoneNumber()}</td>
       <td>${provider.getPassword()}</td>
       <td>${provider.getServiceCategory()}</td>
       <td>${provider.getServiceDetails()}</td>
       <td>${provider.getCreatedAt()}</td>
       <td>${provider.getUpdatedAt()}</td>
       <td>${provider.getIsAvailable()}</td>
       
       <td>
       <a href = "updateService.jsp?ProviderId=${provider.getProviderId()}&FullName=${provider.getFullName()}&Email=${provider.getEmail()}&Address=${provider.getAddress()}&PhoneNumber=${provider.getPhoneNumber()}&Password=${provider.getPassword()}&ServiceCategory=${provider.getServiceCategory()}&ServiceDetails=${provider.getServiceDetails()}&CreatedAt=${provider.getCreatedAt()}&UpdatedAt=${provider.getUpdatedAt()}&IsAvailable=${provider.getIsAvailable()}">
           <button>Update</button>
       </a>
       
       <form action="deleteServiceproviders" method= "post">
       		<input type ="hidden" name = "type" value = "ServiceProvider"/>
       		<input type ="hidden" name = "ProviderId" value = "${provider.getProviderId()}"/>
         	<button>Delete</button>
       </form>
       
       
       </td>
       
    </tr>
    </c:forEach>
    
</table>

</body>
</html>