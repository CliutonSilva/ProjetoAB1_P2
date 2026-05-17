package br.ufal.ic.myfood.exceptions;
public class PedidoNaoProntoPrepException extends MyFoodException {
    public PedidoNaoProntoPrepException() { super("Nao e possivel liberar um produto que nao esta sendo preparado"); }
}
