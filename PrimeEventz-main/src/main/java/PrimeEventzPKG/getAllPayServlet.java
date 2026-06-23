package PrimeEventzPKG;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/getAllPayServlet")
public class getAllPayServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<paymentModel> allPayment = paymentController.getAllpayment();

        // Mask card and CVV in Java before sending to JSP
        List<paymentModel> maskedPayments = allPayment.stream().map(payment -> {
            String cardNum = payment.getCardNum();
            String maskedCard = cardNum.length() >= 8
                    ? cardNum.substring(0, 4) + "" + cardNum.substring(cardNum.length() - 4)
                    : "Invalid";

            payment.setCardNum(maskedCard);
            payment.setCvv("*");
            return payment;
        }).collect(Collectors.toList());

        request.setAttribute("allPayment", maskedPayments);
        RequestDispatcher dispatcher = request.getRequestDispatcher("displayPayment.jsp");
        dispatcher.forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}