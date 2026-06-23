package PrimeEventzPKG;

import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.*;
import javax.servlet.http.*;

@WebServlet("/equipmentCreateServlet")
@MultipartConfig(fileSizeThreshold = 1024 * 1024 * 2,    // 2MB
                 maxFileSize = 1024 * 1024 * 10,         // 10MB
                 maxRequestSize = 1024 * 1024 * 50)      // 50MB
public class equipmentCreateServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Folder where images will be saved
    private static final String UPLOAD_DIR = "images";

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Get other form fields
        String name = request.getParameter("name");
        String category = request.getParameter("category");
        String priceStr = request.getParameter("pricePerDay");
        double pricePerDay = 0.0; // Default value in case of error

        if (priceStr != null && !priceStr.trim().isEmpty()) {
            pricePerDay = Double.parseDouble(priceStr);
        } else {
            System.out.println("Error: pricePerDay is null or empty!");
        }
        String description = request.getParameter("description");

        // Handle image upload
        Part filePart = request.getPart("image");
        String fileName = extractFileName(filePart);
        String uploadPath = getServletContext().getRealPath("") + File.separator + UPLOAD_DIR;

        // Create folder if it doesn't exist
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) uploadDir.mkdir();

        // Save the file
        filePart.write(uploadPath + File.separator + fileName);

        
        
        // Insert into DB
        boolean isInserted = equipmentController.insertEquipment(name, category, pricePerDay, description, fileName);

        if (isInserted) {
            response.getWriter().println("<script>alert('Equipment Added Successfully'); window.location.href='equipmentGetAllServlet';</script>");
        } else {
            RequestDispatcher rd = request.getRequestDispatcher("addEquipment.jsp");
            rd.forward(request, response);
        }
    }

    // Helper to extract filename from content-disposition header
    private String extractFileName(Part part) {
        String contentDisp = part.getHeader("content-disposition");
        for (String token : contentDisp.split(";")) {
            if (token.trim().startsWith("filename")) {
                return token.substring(token.indexOf("=") + 2, token.length() - 1);
            }
        }
        return "default.jpg";
    }
}
