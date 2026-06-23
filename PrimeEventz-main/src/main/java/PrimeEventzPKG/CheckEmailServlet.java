package PrimeEventzPKG;

import java.io.IOException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/checkEmail")
public class CheckEmailServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String email = request.getParameter("email");
        boolean isTaken = userController.isEmailTaken(email);

        response.setContentType("text/plain");
        response.getWriter().write(isTaken ? "taken" : "available");
    }
}
