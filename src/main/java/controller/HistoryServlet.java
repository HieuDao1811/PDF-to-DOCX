package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.bean.UploadFile;
import model.bo.UploadFileBO;

import java.io.IOException;
import java.util.List;

/**
 * Servlet implementation class HistoryServlet
 */
@WebServlet("/HistoryServlet")
public class HistoryServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	private UploadFileBO uploadFileBO = new UploadFileBO();
	
    public HistoryServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		Integer uid = null;
		
		if(session != null) {
			uid = (Integer) session.getAttribute("uid");
		}
		
		if(uid == null) {
			response.sendRedirect("login.jsp");
			return;
		}
		
		List<UploadFile> histories = uploadFileBO.getFileByUser(uid);
        request.setAttribute("histories", histories);

        request.getRequestDispatcher("history.jsp").forward(request, response);
	}

}
