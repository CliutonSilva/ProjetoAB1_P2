package br.ufal.ic.myfood.exceptions;
public class EmpresaNaoEncontradaException extends MyFoodException {
    public EmpresaNaoEncontradaException() { super("Nao existe empresa com esse nome"); }
}
