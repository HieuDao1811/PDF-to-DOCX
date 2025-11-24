package model.bo;

import model.bean.User;
import model.dao.CheckLoginDAO;

public class CheckLoginBO {
	CheckLoginDAO checkLoginDAO = new CheckLoginDAO();
	
	public User checkLogin(String username, String password) {
		return checkLoginDAO.checkLogin(username, password);
	}
}
