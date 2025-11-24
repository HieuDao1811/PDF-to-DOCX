package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.bean.User;
import model.bo.CheckLoginBO;

import java.io.IOException;

/**
 * Servlet implementation class CheckLoginServlet
 */
@WebServlet("/CheckLoginServlet")
public class CheckLoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CheckLoginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		
		CheckLoginBO checkLoginBO = new CheckLoginBO();
		User user = checkLoginBO.checkLogin(username, password);
		
		if(user != null) {
			HttpSession session = request.getSession();
			session.setAttribute("uid", user.getId());
			session.setAttribute("fullname", user.getFullname());
			
			response.sendRedirect("home.jsp");
		} else {
			 request.setAttribute("error", "Sai tên đăng nhập hoặc mật khẩu");
	         request.getRequestDispatcher("login.jsp").forward(request, response);
		}
	}

}
