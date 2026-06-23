package PrimeEventzPKG;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/deleteServiceproviders")
public class deleteServiceproviders extends HttpServlet {
	private static final long serialVersionUID = 1L;
  
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		
	}

	
	// Handle POST requests for deleting service providers
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		// Retrieve the request parameters
		String type = request.getParameter("type").trim();
		int ProviderId = Integer.parseInt(request.getParameter("ProviderId").trim());
		
		// Call the controller to delete data
		boolean isTrue;
		isTrue = serviceController.deletedata(ProviderId);
		
		if(isTrue == true) {
			 // If deletion is successful, display an alert and redirect based on type
			String alertMessage = "Data Delete Successful";
			
			if("ServiceProvider".equals(type)) {
				response.getWriter().println("<script>alert('"+alertMessage+"');window.location.href='adminDashboard.jsp';</script>" );
			}else if("ByAdmin".equals(type)) {
				response.getWriter().println("<script>alert('"+alertMessage+"');window.location.href='servicegetallServlet';</script>" );
			}
			
			
			
			
		     }
		
		else {
			 // If deletion fails, retrieve details of the event and forward to an error page
			List<serviceModel> eventDetails = serviceController.getById(ProviderId);
			request.setAttribute("eventDetails", eventDetails);
			
			RequestDispatcher dispatcher = request.getRequestDispatcher("worng.jsp");
			dispatcher.forward(request, response);
		    
		    }
		
	}

}