package controller;

import model.Login;
import model.LoginService;

public class LoginController {
    private LoginService loginService;

    public LoginController() {
        this.loginService = new LoginService();  
    }

    public boolean salvar(Login conta) throws Exception {
        System.out.println("Chegou na camada controller");
        System.out.println("Vou acionar a camada Model de serviço para autenticação");
        return loginService.autenticar(conta);
    }
}
