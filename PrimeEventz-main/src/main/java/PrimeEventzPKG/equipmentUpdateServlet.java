package PrimeEventzPKG;

import java.io.File;
import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.*;
import javax.servlet.http.*;

@WebServlet("/equipmentUpdateServlet")
@MultipartConfig(fileSizeThreshold = 1024 * 1024 * 2,    // 2MB
                 maxFileSize = 1024 * 1024 * 10,         // 10MB
                 maxRequestSize = 1024 * 1024 * 50)      // 50MB
public class equipmentUpdateServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Get form fields
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String category = request.getParameter("category");
        double pricePerDay = Double.parseDouble(request.getParameter("pricePerDay"));
        String description = request.getParameter("description");
        
        // Handle image upload (optional)
        Part filePart = request.getPart("image");
        String fileName = null;
        String uploadPath = getServletContext().getRealPath("") + File.separator + "images";

        // Check if the file part is present (i.e., if the user uploaded a new image)
        if (filePart != null && filePart.getSize() > 0) {
            fileName = extractFileName(filePart);
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) uploadDir.mkdir();

            // Save the new image file to the images directory
            filePart.write(uploadPath + File.separator + fileName);
        } else {
            // If no new image is uploaded, get the existing image name
            fileName = request.getParameter("existingImage"); // This should be passed from the form as a hidden field
        }

        // Update the equipment in DB
        boolean isUpdated = equipmentController.updateEquipment(id, name, category, pricePerDay, description, fileName);

        // Redirect to the equipment list page with a success or failure message
        if (isUpdated) {
            response.getWriter().println("<script>alert('Equipment Updated Successfully'); window.location.href='equipmentGetAllServlet';</script>");
        } else {
            response.getWriter().println("<script>alert('Failed to update Equipment'); window.location.href='equipmentGetAllServlet';</script>");
        }
    }
    

    private String extractFileName(Part part) {
        String contentDisp = part.getHeader("content-disposition");
        for (String token : contentDisp.split(";")) {
            if (token.trim().startsWith("filename")) {
                return token.substring(token.indexOf("=") + 2, token.length() - 1);
            }
        }
        return "default.jpg";  // Default image in case no image is uploaded
    }
}
