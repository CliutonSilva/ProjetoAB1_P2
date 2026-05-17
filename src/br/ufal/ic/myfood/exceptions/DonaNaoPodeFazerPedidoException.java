package br.ufal.ic.myfood.exceptions;
public class DonaNaoPodeFazerPedidoException extends MyFoodException {
    public DonaNaoPodeFazerPedidoException() { super("Dono de empresa nao pode fazer um pedido"); }
}
