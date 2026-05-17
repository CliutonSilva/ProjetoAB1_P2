package br.ufal.ic.myfood.exceptions;
public class NadaParaEntregarException extends MyFoodException {
    public NadaParaEntregarException() { super("Nao existe nada para ser entregue com esse id"); }
}
