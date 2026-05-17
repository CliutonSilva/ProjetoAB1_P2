package br.ufal.ic.myfood.exceptions;
public class EntregaNaoEncontradaException extends MyFoodException {
    public EntregaNaoEncontradaException() { super("Nao existe entrega com esse id"); }
}
