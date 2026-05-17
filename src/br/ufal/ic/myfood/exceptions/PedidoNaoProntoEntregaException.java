package br.ufal.ic.myfood.exceptions;
public class PedidoNaoProntoEntregaException extends MyFoodException {
    public PedidoNaoProntoEntregaException() { super("Pedido nao esta pronto para entrega"); }
}
