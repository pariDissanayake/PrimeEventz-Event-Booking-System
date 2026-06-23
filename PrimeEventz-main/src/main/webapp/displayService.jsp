<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>All Service Providers - PrimeEventz</title>
    <link rel="stylesheet" href="styles/readServiceStyles.css">
</head>
<body>
    <jsp:include page="navbar.jsp" />

    <div class="container">
        <h2 class="title">All Registered Service Providers</h2>
        <!-- Table to display all service providers -->
        <table class="provider-table">
            <thead>
                <tr>
                    <th>Provider ID</th>
                    <th>Full Name</th>
                    <th>Email</th>
                    <th>Address</th>
                    <th>Phone</th>
                    <th>Category</th>
                    <th>Details</th>
                    <th>Created At</th>
                    <th>Updated At</th>
                    <th>Status</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
            <!-- Loop through all service providers using list-->
                <c:forEach var="All_Providers" items="${AllServiceProviders}">
                    <tr>
                        <td data-label="Provider ID">${All_Providers.providerId}</td>
                        <td data-label="Full Name">${All_Providers.fullName}</td>
                        <td data-label="Email">${All_Providers.email}</td>
                        <td data-label="Address">${All_Providers.address}</td>
                        <td data-label="Phone">${All_Providers.phoneNumber}</td>
                        <td data-label="Category">${All_Providers.serviceCategory}</td>
                        <td data-label="Details">${All_Providers.serviceDetails}</td>
                        <td data-label="Created At">${All_Providers.createdAt}</td>
                        <td data-label="Updated At">${All_Providers.updatedAt}</td>
                        <td data-label="Status">${All_Providers.isAvailable}</td>
                        <td data-label="Actions">
                        
                          <!-- Link to update the selected provider -->
                            <a href="updateService.jsp?ProviderId=${All_Providers.providerId}&FullName=${All_Providers.fullName}&Email=${All_Providers.email}&Address=${All_Providers.address}&PhoneNumber=${All_Providers.phoneNumber}&Password=${All_Providers.password}&ServiceCategory=${All_Providers.serviceCategory}&ServiceDetails=${All_Providers.serviceDetails}&CreatedAt=${All_Providers.createdAt}&UpdatedAt=${All_Providers.updatedAt}&IsAvailable=${All_Providers.isAvailable}">
                                <button>Update</button>
                            </a>
                             <!-- Form to delete the selected provider -->
                            <form action="deleteServiceproviders" method="post" style="display:inline;">
                                <input type="hidden" name="type" value="ServiceProvider"/>
                                <input type="hidden" name="ProviderId" value="${All_Providers.providerId}"/>
                                <button type="submit">Delete</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</body>
</html>