package PrimeEventzPKG;

import java.io.IOException;
import java.util.List;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/equipmentDisplayUserServlet")
public class equipmentDisplayUserServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            List<equipmentModel> equipmentList = equipmentController.getAllEquipments();
            request.setAttribute("equipmentList", equipmentList);

            RequestDispatcher dispatcher = request.getRequestDispatcher("equipmentDisplay.jsp");
            dispatcher.forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Error loading equipment.");
            request.getRequestDispatcher("error.jsp").forward(request, response);
        }
    }
}
