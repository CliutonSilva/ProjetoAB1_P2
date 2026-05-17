package br.ufal.ic.myfood.exceptions;
public class DoisPedidosAbertosException extends MyFoodException {
    public DoisPedidosAbertosException() { super("Nao e permitido ter dois pedidos em aberto para a mesma empresa"); }
}
