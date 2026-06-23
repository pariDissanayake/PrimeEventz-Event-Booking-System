package PrimeEventzPKG;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/deleteProfilePicServlet")
public class deleteProfilePicServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String UPLOAD_DIR = "images";

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        HttpSession session = request.getSession();
        userModel user = (userModel) session.getAttribute("user");

        String currentPic = user.getProfilePic();
        if (currentPic != null && !currentPic.equals("default.jpg")) {
            // Delete the file from server
            String appPath = request.getServletContext().getRealPath("");
            File picFile = new File(appPath + File.separator + UPLOAD_DIR + File.separator + currentPic);
            if (picFile.exists()) {
                picFile.delete();
            }
        }

        // Set to default in DB
        try (Connection con = DBConnection.getConnection()) {
            String sql = "UPDATE users SET profile_pic = ? WHERE id = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, "default.jpg");
            pst.setInt(2, id);
            pst.executeUpdate();

            // Update session object
            user.setProfilePic("default.jpg");
            session.setAttribute("user", user);

            response.sendRedirect("userUpdate.jsp");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error deleting profile picture.");
            request.getRequestDispatcher("userUpdate.jsp").forward(request, response);
        }
    }
}
