package br.ufal.ic.myfood.exceptions;
public class SemPedidoParaEntregaException extends MyFoodException {
    public SemPedidoParaEntregaException() { super("Nao existe pedido para entrega"); }
}
