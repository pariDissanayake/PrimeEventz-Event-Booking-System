package PrimeEventzPKG;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/serviceLoginservlet")
public class serviceLoginservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		PrintWriter out= response.getWriter();
		response.setContentType("text/html");
		 
		String Email =request.getParameter("Email");
	    String Password=request.getParameter("Password");
	    
	    System.out.println(Email);
	    boolean isTrue;
	    
	    isTrue = serviceController.validate(Email, Password);
	    
	    if(isTrue == true) {
	    	
	       List<serviceModel> prodetails =  serviceController.getserviceProvider(Email);
	       request.setAttribute("prodetails", prodetails);
	    	
	       RequestDispatcher dis = request.getRequestDispatcher("welcome.jsp");
	       dis.forward(request, response);
	       
	    }
	    else {
		out.println("<script type ='trxt/javascript'>");
		out.println("alert('Your user name or password incorrect');");
		out.println("location ='userLoginService.jsp'");
		out.println("</script>");
	    	
	   }

}
}
