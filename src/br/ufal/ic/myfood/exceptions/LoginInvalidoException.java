package br.ufal.ic.myfood.exceptions;

public class LoginInvalidoException extends MyFoodException {
    public LoginInvalidoException() {
        super("Login ou senha invalidos");
    }
}
