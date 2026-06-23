package PrimeEventzPKG;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


//Servlet to display all services to end users
@WebServlet("/servicedisplayalluser")
public class servicedisplayalluser extends HttpServlet {
	private static final long serialVersionUID = 1L;
  
	// Handle GET requests

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		List<serviceModel> AllServiceProviders = serviceController.getAllBook();
		request.setAttribute("AllServiceProviders", AllServiceProviders);
		
		// Forward the request to userDisplayService.jsp
		RequestDispatcher dispatcher = request.getRequestDispatcher("userDisplayService.jsp");
		dispatcher.forward(request, response);
	}	
	
	// Handle POST requests 
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		doGet(request , response);

	}	

}