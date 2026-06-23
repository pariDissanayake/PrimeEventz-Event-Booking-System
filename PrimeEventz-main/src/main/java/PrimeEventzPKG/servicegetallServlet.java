package PrimeEventzPKG;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/servicegetallServlet")
public class servicegetallServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
  

    // Handle GET requests

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		  // Retrieve all service provider details from the controller
		
		List<serviceModel> AllServiceProviders = serviceController.getAllBook();
		// Add the retrieved list as a request attribute
		request.setAttribute("AllServiceProviders", AllServiceProviders);
		
		
		// Forward the request to the JSP page for displaying the data
		RequestDispatcher dispatcher = request.getRequestDispatcher("displayService.jsp");
		dispatcher.forward(request, response);
	}	
	
	// Handle POST requests by delegating to the GET method
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		doGet(request , response);

	}	

}