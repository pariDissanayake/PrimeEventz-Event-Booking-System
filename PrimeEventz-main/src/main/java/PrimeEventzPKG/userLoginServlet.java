package PrimeEventzPKG;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/userLoginServlet")
public class userLoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        Connection con = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            con = DBConnection.getConnection();
            String sql = "SELECT * FROM users WHERE email = ? AND password = ?";
            pst = con.prepareStatement(sql);
            pst.setString(1, email);
            pst.setString(2, password);
            rs = pst.executeQuery();

            if (rs.next()) {
                userModel user = new userModel(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("password"),
                        rs.getString("telephone"),
                        rs.getString("address"),
                        rs.getString("roletype"),
                        rs.getString("profile_pic") != null ? rs.getString("profile_pic") : "default.jpg"
                );

                HttpSession session = request.getSession();
                session.setAttribute("user", user);
                session.setAttribute("username", user.getName());
                session.setAttribute("roletype", user.getRoletype());

                // Redirect user based on role
                if ("admin".equalsIgnoreCase(user.getRoletype())) {
                    response.sendRedirect("adminDashboard.jsp");
                } else {
                    response.sendRedirect("welcome.jsp");
                }
            } else {
                request.setAttribute("error", "Invalid email or password.");
                RequestDispatcher dispatcher = request.getRequestDispatcher("userLogin.jsp");
                dispatcher.forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "An error occurred. Please try again.");
            RequestDispatcher dispatcher = request.getRequestDispatcher("userLogin.jsp");
            dispatcher.forward(request, response);

        } finally {
            try {
                if (rs != null) rs.close();
                if (pst != null) pst.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
