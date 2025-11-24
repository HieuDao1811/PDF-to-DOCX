package model.bo;

import model.bean.User;
import model.dao.RegisterDAO;

public class RegisterBO {

    private RegisterDAO registerDAO = new RegisterDAO();

    public boolean isUsernameExists(String username) {
        return registerDAO.isUsernameExists(username);
    }

    public boolean register(User user) {
        return registerDAO.insertUser(user);
    }
}
