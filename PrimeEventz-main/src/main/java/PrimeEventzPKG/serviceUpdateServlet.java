package PrimeEventzPKG;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

//Servlet for updating service provider details
@WebServlet("/serviceUpdateServlet")
public class serviceUpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
  
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
	}

	 // Handles POST requests for updating service provider details
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		//Read all form data from the request parameter
	     int ProviderId = Integer.parseInt(request.getParameter("ProviderId"));
		 String FullName = request.getParameter("FullName");
		 String Email =request.getParameter("Email").trim();
		 String Address=request.getParameter("Address");
		 String PhoneNumber=request.getParameter("PhoneNumber");
		 String Password=request.getParameter("Password");
		 String ServiceCategory=request.getParameter("ServiceCategory");
		 String ServiceDetails=request.getParameter("ServiceDetails");
		 String CreatedAt=request.getParameter("CreatedAt");
		 String UpdatedAt=request.getParameter("UpdatedAt");
		 String IsAvailable=request.getParameter("IsAvailable");
		 
		  // Call the controller method to update data in the database
		 boolean isTrue;
		 isTrue = serviceController.updatedata(ProviderId, FullName, Email, Address, PhoneNumber, Password, ServiceCategory, ServiceDetails, CreatedAt, UpdatedAt, IsAvailable);
		 
		// If update is successful, show an alert and redirect to the list page
		 if (isTrue) {
		  
		        String alertMessage = "Update Successful!";
		        response.setContentType("text/html");
		        response.getWriter().println("<script>alert('" + alertMessage + "'); window.location.href='servicegetallServlet';</script>");
		    } else {
		    	// If update fails, forward to an error page
		       
		        RequestDispatcher dis2 = request.getRequestDispatcher("wrong.jsp");
		        dis2.forward(request, response);
		    }
		 
	}

}