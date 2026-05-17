package br.ufal.ic.myfood.exceptions;

public class MercadoInvalidoException extends MyFoodException {
    public MercadoInvalidoException() {
        super("Nao e um mercado valido");
    }
}
