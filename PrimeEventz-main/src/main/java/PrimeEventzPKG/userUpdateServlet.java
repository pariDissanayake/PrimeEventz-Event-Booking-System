package PrimeEventzPKG;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/userUpdateServlet")
@MultipartConfig(fileSizeThreshold = 1024 * 1024 * 2, // 2mb image ekak
                 maxFileSize = 1024 * 1024 * 10,      // 10mb image ekak
                 maxRequestSize = 1024 * 1024 * 50)   // 50mb image ekak

public class userUpdateServlet extends HttpServlet {
	
    private static final long serialVersionUID = 1L;
    private static final String UPLOAD_DIR = "images"; // Directory where images will be stored on the server.....
    
    //used to handle POST requests for updating user details
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	// Get the action from the form to update the profile picture...
        String action = request.getParameter("action");

        // Initialize Database connection default null ..
        Connection con = null;
        PreparedStatement pst = null;

        try {
        	//Get connection to the database
            con = DBConnection.getConnection();

            if ("Update Profile Picture".equals(action)) {
                // Handle profile picture update (ooc concept Abstraction method provides a simple interface to get a connection to the database, without exposing the details of how the connection is established.)
                Part filePart = request.getPart("profilePic");
                String fileName = extractFileName(filePart);
                String profilePicPath = null;

                if (fileName != null && !fileName.isEmpty()) {
                	
                    // Get the server path where the image will be saved
                    String appPath = request.getServletContext().getRealPath("");
                    String uploadPath = appPath + File.separator + UPLOAD_DIR;
                    
                    
                    // Create directory if it does not exist
                    File uploadDir = new File(uploadPath);
                    if (!uploadDir.exists()) {
                        uploadDir.mkdir();
                    }

                    // Save the file to the images folder
                    filePart.write(uploadPath + File.separator + fileName);
                    profilePicPath = fileName;
                } else {
                	
                    profilePicPath = "user.png"; // Default profile picture if no file selected
                }

             // Update profile picture in the database (ooc Encapsulation)
                String sql = "UPDATE users SET profile_pic = ? WHERE id = ?";
                pst = con.prepareStatement(sql);
                pst.setString(1, profilePicPath);// Profile picture path
                pst.setInt(2, Integer.parseInt(request.getParameter("id")));

                int rowsUpdated = pst.executeUpdate();
                if (rowsUpdated > 0) {
                	
                	// Update session with the new profile picture (Encapsulation and Abstraction)
                    HttpSession session = request.getSession();
                    userModel updatedUser = (userModel) session.getAttribute("user");// userModel encapsulates user data
                    updatedUser.setProfilePic(profilePicPath);
                    session.setAttribute("user", updatedUser);
                    response.sendRedirect("userUpdate.jsp");
                    
                } else {
                	
                    request.setAttribute("error", "Failed to update profile picture.");
                    request.getRequestDispatcher("userUpdate.jsp").forward(request, response);
                }

            } else if ("Save Changes".equals(action)) {
                // Handle saving other details (name, email, etc.)
                int id = Integer.parseInt(request.getParameter("id"));
                String name = request.getParameter("name");
                String email = request.getParameter("email");
                String telephone = request.getParameter("telephone");
                String address = request.getParameter("address");

                // Get the existing profile picture (if not changing)
                String profilePicPath = request.getParameter("existingProfilePic");
                if (profilePicPath == null) {
                    profilePicPath = "default-avatar.jpg"; // fallback
                }

                // Update user details in the database
                String sql = "UPDATE users SET name = ?, email = ?, telephone = ?, address = ?, profile_pic = ? WHERE id = ?";
                pst = con.prepareStatement(sql);
                pst.setString(1, name);
                pst.setString(2, email);
                pst.setString(3, telephone);
                pst.setString(4, address);
                pst.setString(5, profilePicPath); // Update profile picture if no change
                pst.setInt(6, id);

                int rowsUpdated = pst.executeUpdate();
                if (rowsUpdated > 0) {
                    // Create updated userModel object and set session data
                    HttpSession session = request.getSession();
                    userModel updatedUser = new userModel(id, name, email, null, telephone, address, "user", profilePicPath);
                    session.setAttribute("user", updatedUser);

                    response.sendRedirect("profile.jsp");
                } else {
                    request.setAttribute("error", "Failed to save user details.");
                    request.getRequestDispatcher("userUpdate.jsp").forward(request, response);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "An error occurred while updating the user.");
            request.getRequestDispatcher("userUpdate.jsp").forward(request, response);
        } finally {
            try {
                if (pst != null) pst.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // Utility method to extract file name from content-disposition header
    private String extractFileName(Part part) {
        for (String cd : part.getHeader("content-disposition").split(";")) {
            if (cd.trim().startsWith("filename")) {
                return new File(cd.substring(cd.indexOf('=') + 1).trim().replace("\"", "")).getName();
            }
        }
        return null;
    }
}
