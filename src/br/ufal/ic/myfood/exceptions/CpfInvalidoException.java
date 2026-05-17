package br.ufal.ic.myfood.exceptions;

public class CpfInvalidoException extends MyFoodException {
    public CpfInvalidoException() {
        super("CPF invalido");
    }
}
