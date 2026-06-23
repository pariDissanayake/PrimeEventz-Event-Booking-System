package PrimeEventzPKG;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/serviceProviderAddServlet")
public class serviceProviderAddServlet extends HttpServlet {
private static final long serialVersionUID = 1L;
  

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		int ProviderId = Integer.parseInt(request.getParameter("ProviderId").trim());
		System.out.println(ProviderId);
		
		try {
			List<serviceModel> addProvider = serviceController.getByProviderId(ProviderId);
			request.setAttribute("prodetails", addProvider);
		}catch(Exception e) {
			
			e.getStackTrace();
		}
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("AdminService.jsp");
		dispatcher.forward(request, response);
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		int ProviderId = Integer.parseInt(request.getParameter("ProviderId"));
		
		try {
			List<serviceModel> addProvider = serviceController.getByProviderId(ProviderId);
			request.setAttribute("addProvider", addProvider);
			
			
		}catch(Exception e) {
			
			e.getStackTrace();
		}
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("displayService.jsp");
		dispatcher.forward(request, response);
		
		
		
	}

}
