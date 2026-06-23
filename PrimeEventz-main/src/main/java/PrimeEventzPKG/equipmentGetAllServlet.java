package PrimeEventzPKG;

import java.io.IOException;
import java.util.List;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/equipmentGetAllServlet")
public class equipmentGetAllServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            // Retrieve all equipment from controller
            List<equipmentModel> equipmentList = equipmentController.getAllEquipments();
            request.setAttribute("equipmentList", equipmentList);

            // Determine view (admin or user)
            String view = request.getParameter("view");
            String page = "equipmentList.jsp"; // Default: user view

            if ("admin".equalsIgnoreCase(view)) {
                page = "equipmentList.jsp";
            }

            // Forward to appropriate page
            RequestDispatcher dispatcher = request.getRequestDispatcher(page);
            dispatcher.forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Error retrieving equipment list.");
            RequestDispatcher dispatcher = request.getRequestDispatcher("error.jsp");
            dispatcher.forward(request, response);
        }
    }
}
