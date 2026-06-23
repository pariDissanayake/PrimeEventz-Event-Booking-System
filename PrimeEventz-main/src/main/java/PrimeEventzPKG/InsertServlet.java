package PrimeEventzPKG;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/InsertServlet")
public class InsertServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
      
	// Handles POST request when  booking form is submitted
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		// Get form data from request
		int user_id = Integer.parseInt(request.getParameter("user_id"));
		String event_type = request.getParameter("event_type");
		String venue = request.getParameter("venue");
		int no_of_guests = Integer.parseInt(request.getParameter("no_of_guests"));
		String requested_date = request.getParameter("requested_date").trim();
		String requested_time = request.getParameter("requested_time").trim();
		String budget_range = request.getParameter("budget_range");
		String special_requests = request.getParameter("special_requests");
		String payment_status = request.getParameter("payment_status");
		String booking_date = request.getParameter("booking_date");
		String[] servicesArray = request.getParameterValues("services");
		String services = String.join(", ", servicesArray); 
		
		
		
		// Check if the requested time slot is available
		boolean isValidTime ;
		
		try {
			isValidTime = BookingController.isValidTime(requested_date, requested_time);
			
			// If not available, show alert and redirect to booking form
			if(isValidTime==false) {
				response.getWriter().println("<script> alert('Time is Already Booked !');window.location.href='insert_booking.jsp'</script>");
				return;
			}
		}catch(Exception e) {
			e.getStackTrace();
		}
		
	
		try {
			// Insert booking data
			boolean isTrue;
			isTrue = BookingController.insertdata(user_id,event_type,venue,no_of_guests,requested_date,requested_time,budget_range,special_requests,payment_status,booking_date,services);
		
			// If successful, show success alert and redirect to welcome page
			if(isTrue == true) {
				String alertMessage = "Data Insertion Successful";
				response.getWriter().println("<script> alert('"+alertMessage+"');window.location.href='welcome.jsp'</script>");
			}
			
			// If failed, forward to error page
			else {
				RequestDispatcher dis2 = request.getRequestDispatcher("wrong.jsp");
				dis2.forward(request, response);
			}
		}catch(Exception e){
			
		}
		
		
		
		
	}
	

}