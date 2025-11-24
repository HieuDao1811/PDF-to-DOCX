package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import model.bo.UploadFileBO;
import model.dao.UploadFileDAO;

import java.io.File;
import java.io.IOException;

/**
 * Servlet implementation class UploadFileServlet
 */
@WebServlet("/UploadFileServlet")
@MultipartConfig(
	    fileSizeThreshold = 1024 * 1024 * 2,   // 2 MB
	    maxFileSize       = 1024 * 1024 * 50,  // 50 MB
	    maxRequestSize    = 1024 * 1024 * 500  // 500 MB
	)
public class UploadFileServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public UploadFileServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		Integer uid = (Integer) session.getAttribute("uid");
		
		if (uid == null) {
            response.sendRedirect("login.jsp");
            return;
        }
		
		Part filePart = request.getPart("filePDF");
        String fileName = filePart.getSubmittedFileName();
        
        //Kiem tra pdf
        if (!fileName.toLowerCase().endsWith(".pdf")) {
            request.setAttribute("error", "Chỉ chấp nhận file PDF.");
            request.getRequestDispatcher("home.jsp").forward(request, response);
            return;
        }
        
        //Lay duong dan thu muc /uploadservlet 
        String uploadDir = getServletContext().getRealPath("/uploads");
        File folder = new File(uploadDir);
        if(!folder.exists()) {
        	folder.mkdirs();
        }
        
        File pdfFile = new File(folder, fileName);
        filePart.write(pdfFile.getAbsolutePath());
        
        String baseName = fileName.substring(0, fileName.lastIndexOf('.'));
        String outputName = baseName + "_converted.docx";
        
        UploadFileBO uploadFileBO = new UploadFileBO();
        uploadFileBO.upload(uid, fileName, outputName);
        
        response.sendRedirect("home.jsp");
	}

}
