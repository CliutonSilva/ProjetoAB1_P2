package br.ufal.ic.myfood.exceptions;
public class PedidoEmAbertoException extends MyFoodException {
    public PedidoEmAbertoException() { super("Nao existe pedido em aberto"); }
}
