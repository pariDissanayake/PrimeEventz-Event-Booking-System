<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="PrimeEventzPKG.equipmentModel" %>
<%
    PrimeEventzPKG.userModel user = (PrimeEventzPKG.userModel) session.getAttribute("user");
    if (user == null || !"admin".equalsIgnoreCase(user.getRoletype())) {
        response.sendRedirect("userLogin.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Equipment List</title>
    <link rel="stylesheet" type="text/css" href="styles/equipmentList.css">
    
</head>
<body>
    <jsp:include page="navbar.jsp" />
    <header>
        <h2>All Equipment</h2>
        <a href="addEquipment.jsp">
            <button>Add Equipment</button>
        </a>
    </header>
    <table border="1">
        <tr>
            <th>Image</th>
            <th>Name</th>
            <th>Category</th>
            <th>Price (LKR/day)</th>
            <th>Description</th>
            <th>Actions</th>
        </tr>

        <%
            List<equipmentModel> equipmentList = (List<equipmentModel>) request.getAttribute("equipmentList");
            if (equipmentList != null && !equipmentList.isEmpty()) {
                for (equipmentModel eq : equipmentList) {
        %>
        
        <tr>
            <td><img src="images/<%= eq.getImage() %>" width="100" height="100"></td>
            <td><%= eq.getName() %></td>
            <td><%= eq.getCategory() %></td>
            <td><%= eq.getPricePerDay() %></td>
            <td><%= eq.getDescription() %></td>
            
            <td>
                <a href="equipmentUpdate.jsp?id=<%= eq.getId() %>">Update</a><br>
                <a href="equipmentDeleteServlet?id=<%= eq.getId() %>" onclick="return confirm('Are you sure you want to delete this equipment?');">Delete</a>
            </td>
   
        </tr>
        <%
                }
            } else {
        %>
        <tr>
            <td colspan="6">No equipment found.</td>
        </tr>
        <%
            }
        %>
    </table>
    
</body>
</html>
