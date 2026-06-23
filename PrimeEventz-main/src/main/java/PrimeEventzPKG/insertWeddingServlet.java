	package PrimeEventzPKG;
	
	import java.io.IOException;
	import javax.servlet.RequestDispatcher;
	import javax.servlet.ServletException;
	import javax.servlet.annotation.WebServlet;
	import javax.servlet.http.HttpServlet;
	import javax.servlet.http.HttpServletRequest;
	import javax.servlet.http.HttpServletResponse;
	
	@WebServlet("/insertWeddingServlet")
	public class insertWeddingServlet extends HttpServlet {
	    private static final long serialVersionUID = 1L;
	
	    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	        // Correct parameter names according to the HTML form
	    String package_name = request.getParameter("package_name");
	    double price = Double.parseDouble(request.getParameter("price"));
	    String services = request.getParameter("services");
	    int guest_capacity = Integer.parseInt(request.getParameter("guest_capacity"));
	    String locations = request.getParameter("locations");
	
	    boolean isTrue;
	
	    // Insert data using eventController
	    isTrue = weddingController.insertdata(package_name, price, services, guest_capacity, locations);
	
	    if (isTrue) {
	        // Success: Redirect to done.jsp with an alert message
	        String alertMessage = "Data Insert Successful";
	        response.getWriter().println("<script> alert('" + alertMessage + "'); window.location.href='getallweddingServlet';</script>");
	    } else {
	        // Failure: Forward to wrong.jsp for an error message
	        RequestDispatcher dis2 = request.getRequestDispatcher("wrong.jsp");
	            dis2.forward(request, response);
	        }
	    }
	}
	
