package PrimeEventzPKG;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/userServlet")
public class userServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Password validation regex: min 8 chars, 1 uppercase, 1 digit, 1 special char
    public boolean isPasswordValid(String password) {
        String passwordPattern = "^(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=])[A-Za-z\\d@#$%^&+=]{8,}$";
        return password.matches(passwordPattern);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Get form data
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");
        String telephone = request.getParameter("telephone");
        String address = request.getParameter("address");
        String roletype = request.getParameter("roletype");

        // Check if email is already taken
        if (userController.isEmailTaken(email)) {
            request.setAttribute("errorMessage", "Email already exists. Please use a different email.");
            RequestDispatcher dis = request.getRequestDispatcher("RegisterUser.jsp");
            dis.forward(request, response);
            return;
        }

        // Validate password format
        if (!isPasswordValid(password)) {
            request.setAttribute("errorMessage", "Password must be at least 8 characters long, contain at least one uppercase letter, one number, and one special character (@, #, $, %, ^, &, +, =).");
            RequestDispatcher dis = request.getRequestDispatcher("RegisterUser.jsp");
            dis.forward(request, response);
            return;
        }

        // Check if passwords match
        if (!password.equals(confirmPassword)) {
            request.setAttribute("errorMessage", "Passwords do not match.");
            RequestDispatcher dis = request.getRequestDispatcher("RegisterUser.jsp");
            dis.forward(request, response);
            return;
        }

        // Insert user data (assuming userController.insertdata handles DB insert)
        boolean isInserted = userController.insertdata(name, email, password, telephone, address, roletype);

        if (isInserted) {
            // Success alert and redirect to login page
            String alertMessage = "Registration Successful!";
            response.getWriter().println("<script> alert('" + alertMessage + "'); window.location.href='userLogin.jsp'; </script>");
        } else {
            request.setAttribute("errorMessage", "Failed to register user. Please try again.");
            RequestDispatcher dis = request.getRequestDispatcher("RegisterUser.jsp");
            dis.forward(request, response);
        }
    }
}
