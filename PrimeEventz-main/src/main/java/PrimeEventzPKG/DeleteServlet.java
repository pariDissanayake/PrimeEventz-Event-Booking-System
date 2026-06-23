package PrimeEventzPKG;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/DeleteServlet")
public class DeleteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int booking_id = Integer.parseInt(request.getParameter("booking_id"));
		int user_id = Integer.parseInt(request.getParameter("user_id"));
	
		boolean isTrue;
		isTrue = BookingController.deletedata(booking_id);
		if(isTrue == true) {
			
			if(user_id==0) {

				String alertMessage = "Approved successfully";
				response.getWriter().println("<script>alert('"+alertMessage+"');"+"window.location.href='GetAllServlet';</script>");
			}else if(user_id!=0) {

				String alertMessage = "Data deletion successfull";
				response.getWriter().println("<script>alert('"+alertMessage+"');"+"window.location.href='UserBookingsServlet?user_id="+user_id+"';</script>");	
			}
			
		}
		
		else {
			List<BookingModel> bookingDetails = BookingController.getById(booking_id);
			request.setAttribute("bookingDetails", bookingDetails);
			
			RequestDispatcher dispatcher = request.getRequestDispatcher("wrong.jsp");
			dispatcher.forward(request, response);
		}
		
	}

}
