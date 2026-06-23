package PrimeEventzPKG;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class deleteServlet
 */
@WebServlet("/DeleteWeddingServlet")
public class DeleteWeddingServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String id= request.getParameter("id");
		boolean isTrue;
		isTrue = weddingController.deletedata(id);
		if(isTrue == true) {
			String alertMessage = "Data Delete Successful";
			response.getWriter().println("<script>alert('"+alertMessage+"');"+"window.location.href='getallweddingServlet';</script>");
		}
		
		else {
			List<WeddingModel>eventDetails = weddingController.getById(id);
			request.setAttribute("eventDetails", eventDetails);
			
			RequestDispatcher dispacher= request.getRequestDispatcher("wrong.jsp");
			dispacher.forward(request, response);
		}
	}

}
