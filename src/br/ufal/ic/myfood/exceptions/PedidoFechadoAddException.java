package br.ufal.ic.myfood.exceptions;
public class PedidoFechadoAddException extends MyFoodException {
    public PedidoFechadoAddException() { super("Nao e possivel adcionar produtos a um pedido fechado"); }
}
