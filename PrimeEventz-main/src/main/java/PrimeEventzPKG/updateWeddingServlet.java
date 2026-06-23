package PrimeEventzPKG;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/updateWeddingServlet")
public class updateWeddingServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String id= request.getParameter("id");
		String package_name = request.getParameter("package_name");
		double price = Double.parseDouble(request.getParameter("price"));
        String services = request.getParameter("services");
        int guest_capacity = Integer.parseInt(request.getParameter("guest_capacity"));
        String locations = request.getParameter("locations");
        
        boolean isTrue;
        isTrue = weddingController.updatedata(id, package_name, String.valueOf(price), services, String.valueOf(guest_capacity), locations);
        if (isTrue==true) {
        	List<WeddingModel> eventdetails = weddingController.getById(id);
        	request.setAttribute("eventdetails", eventdetails);
            
            String alertMessage = "Data Update Successful";
            response.getWriter().println("<script> alert('" + alertMessage + "'); window.location.href='getallweddingServlet';</script>");
        } else {
            
            RequestDispatcher dis2 = request.getRequestDispatcher("wrong.jsp");
            dis2.forward(request, response);
        }
	}

}
