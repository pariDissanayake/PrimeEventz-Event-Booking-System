package PrimeEventzPKG;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/serviceInsertservlet")
public class serviceInsertservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	// Handles POST requests for inserting service provider data
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		// Retrieve form data from the request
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
		 
		 
		// Check if the email already exists in the database
		 if (serviceController.isEmailTaken(Email)) {
		        request.setAttribute("errorMessage", "Email already exists. Please use a different email.");
		        RequestDispatcher dis = request.getRequestDispatcher("insertService.jsp");
		        dis.forward(request, response);
		        return; // Exit the method to prevent further execution
		    }
			
		 
		// Insert data into the database
		 boolean isTrue ;
		   
		 isTrue = serviceController.insertdata(FullName, Email, Address, PhoneNumber, Password, ServiceCategory, ServiceDetails, CreatedAt, UpdatedAt, IsAvailable);
		 
		 
		// Check the result of the insert operation
		 if(isTrue == true) {
			// If successful, display a success message and redirect to all registered service providers page
			 String alertMessage = "Data Insert Successful";
			 response.getWriter().println("<script> alert('"+alertMessage+"'); window.location.href ='servicegetallServlet'</script>");
		 }
		 
		// If failed, forward the user to the wrong  page
		 else {
			 RequestDispatcher dis2 = request.getRequestDispatcher("wrong.jsp");
			 dis2.forward(request, response);
		 }
	}

}