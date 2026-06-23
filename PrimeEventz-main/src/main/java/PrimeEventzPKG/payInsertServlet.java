package PrimeEventzPKG;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Calendar;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/payInsertServlet")
public class payInsertServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Read form inputs
        String firstName = request.getParameter("first_name");
        String lastName = request.getParameter("last_name");
        String email = request.getParameter("email");
        String cardNum = request.getParameter("cardNum");
        String expiry = request.getParameter("expiry_date");
        String cvv = request.getParameter("cvv");

        // Card Number validation (must be exactly 16 digits)
        if (cardNum == null || !cardNum.matches("\\d{16}")) {
            out.println("<html><body>");
            out.println("<h3 style='color:red;'>Card number must be exactly 16 digits.</h3>");
            out.println("<a href='your_form_page.jsp'>Go back</a>");
            out.println("</body></html>");
            return;
        }

        // CVV validation (must be exactly 3 digits)
        if (cvv == null || !cvv.matches("\\d{3}")) {
            out.println("<html><body>");
            out.println("<h3 style='color:red;'>CVV must be exactly 3 digits.</h3>");
            out.println("<a href='your_form_page.jsp'>Go back</a>");
            out.println("</body></html>");
            return;
        }

        // Expiry Date validation (format MM/YY and must not be in the past)
        if (expiry == null || !expiry.matches("^(0[1-9]|1[0-2])/\\d{2}$")) {
            out.println("<html><body>");
            out.println("<h3 style='color:red;'>Expiry date must be in MM/YY format.</h3>");
            out.println("<a href='your_form_page.jsp'>Go back</a>");
            out.println("</body></html>");
            return;
        } else {
            try {
                // Extract month and year from expiry input
                String[] parts = expiry.split("/");
                int inputMonth = Integer.parseInt(parts[0]);
                int inputYear = Integer.parseInt("20" + parts[1]); // Convert YY to YYYY

                // Get current month and year
                Calendar now = Calendar.getInstance();
                int currentMonth = now.get(Calendar.MONTH) + 1;
                int currentYear = now.get(Calendar.YEAR);

                // Validate date is not in the past
                if (inputYear < currentYear || (inputYear == currentYear && inputMonth < currentMonth)) {
                    out.println("<html><body>");
                    out.println("<h3 style='color:red;'>Expiry date cannot be in the past.</h3>");
                    out.println("<a href='your_form_page.jsp'>Go back</a>");
                    out.println("</body></html>");
                    return;
                }

            } catch (NumberFormatException e) {
                out.println("<html><body>");
                out.println("<h3 style='color:red;'>Invalid expiry date format.</h3>");
                out.println("<a href='your_form_page.jsp'>Go back</a>");
                out.println("</body></html>");
                return;
            }
        }

        // Insert the payment data into the database
        boolean isSuccess = paymentController.insertdata(firstName, lastName, email, cardNum, expiry, cvv);

        if (isSuccess) {
            // If successful, show alert and redirect
            String alertMessage = "Payment Successful";
            out.println("<script>alert('" + alertMessage + "'); window.location.href='welcome.jsp';</script>");
        } else {
            // If failed, redirect to error page
            RequestDispatcher dis2 = request.getRequestDispatcher("wrong.jsp");
            dis2.forward(request, response);
        }
    }
}