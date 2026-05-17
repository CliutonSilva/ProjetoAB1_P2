package br.ufal.ic.myfood.exceptions;
public class PedidoFechadoRemoveException extends MyFoodException {
    public PedidoFechadoRemoveException() { super("Nao e possivel remover produtos de um pedido fechado"); }
}
