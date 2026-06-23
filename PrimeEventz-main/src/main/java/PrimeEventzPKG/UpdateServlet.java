package PrimeEventzPKG;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/UpdateServlet")
public class UpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

	// Handles form submission from the update booking form
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		// Read all form data from the request parameter
		int booking_id = Integer.parseInt(request.getParameter("booking_id"));
		int user_id = Integer.parseInt(request.getParameter("user_id"));
		String event_type = request.getParameter("event_type");
		String venue = request.getParameter("venue");
		int no_of_guests = Integer.parseInt(request.getParameter("no_of_guests"));
		String requested_date = request.getParameter("requested_date");
		String requested_time = request.getParameter("requested_time");
		String budget_range = request.getParameter("budget_range");
		String special_requests = request.getParameter("special_requests");
		String payment_status = request.getParameter("payment_status");
		String booking_date = request.getParameter("booking_date");
		String[] servicesArray = request.getParameterValues("services");
		String services = String.join(", ", servicesArray); 
		
		// Call the controller method to update data
		boolean isTrue;
		isTrue = BookingController.updatedata(booking_id, user_id, event_type, venue, no_of_guests, requested_date, requested_time, budget_range, special_requests, payment_status, booking_date, services);
		
		if(isTrue == true) {
			// If update is successful, fetch updated booking details
			List<BookingModel> bookingdetails = BookingController.getById(booking_id);

			// Set booking details as a request attribute
			request.setAttribute("bookingdetails",bookingdetails);
			
			// Show success alert and redirect to user's booking page
			String alertMessage = "Data update Successful";
			response.getWriter().println("<script> alert('"+alertMessage+"');window.location.href='UserBookingsServlet?user_id="+user_id+"'</script>");
		}
		else {
			// If update fails, forward to error page
			RequestDispatcher dis2 = request.getRequestDispatcher("wrong.jsp");
			dis2.forward(request, response);
		}
	}

}