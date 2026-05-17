package br.ufal.ic.myfood.exceptions;

public class EmpresaNaoEncontradaListaException extends MyFoodException {
    public EmpresaNaoEncontradaListaException() {
        super("Empresa nao encontrada");
    }
}
