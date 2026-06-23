package PrimeEventzPKG;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/equipmentDeleteServlet")
public class equipmentDeleteServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idParam = request.getParameter("id");

        try {
            int id = Integer.parseInt(idParam);
            boolean isDeleted = equipmentController.deleteEquipment(id);

            if (isDeleted) {
                response.sendRedirect("equipmentGetAllServlet");
            } else {
                response.getWriter().println("<script>alert('Failed to delete equipment'); window.location.href='equipmentGetAllServlet';</script>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("<script>alert('Invalid ID'); window.location.href='equipmentGetAllServlet';</script>");
        }
    }
}
