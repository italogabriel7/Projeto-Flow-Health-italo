package model;

public class LoginService {

    private final LoginDAO loginDAO;

    public LoginService() {
        this.loginDAO = new LoginDAO();
    }

    public boolean autenticar(Login login) throws Exception {
        return loginDAO.autenticar(login.getEmail(), login.getSenha());
    }
}
