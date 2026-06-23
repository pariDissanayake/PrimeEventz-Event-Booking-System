package PrimeEventzPKG;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/userDeleteServlet")
public class userDeleteServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        
        Connection con = null;
        PreparedStatement pst = null;

        try {
            // Get database connection
            con = DBConnection.getConnection();
            String sql = "DELETE FROM users WHERE id = ?";
            pst = con.prepareStatement(sql);
            pst.setInt(1, id);

            int rowsDeleted = pst.executeUpdate();
            
            if (rowsDeleted > 0) {
                // Invalidate session and redirect to login page
                HttpSession session = request.getSession();
                session.invalidate();
                response.sendRedirect("welcome.jsp");
            } else {
                // Handle failure to delete
                String errorMessage = "Failed to delete the user account.";
                request.setAttribute("error", errorMessage);
                request.getRequestDispatcher("profile.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            String errorMessage = "An error occurred while deleting your account.";
            request.setAttribute("error", errorMessage);
            request.getRequestDispatcher("profile.jsp").forward(request, response);
        } finally {
            try {
                if (pst != null) pst.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
