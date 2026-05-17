package br.ufal.ic.myfood.exceptions;
public class EntregadorInvalidoException extends MyFoodException {
    public EntregadorInvalidoException() { super("Nao e um entregador valido"); }
}
