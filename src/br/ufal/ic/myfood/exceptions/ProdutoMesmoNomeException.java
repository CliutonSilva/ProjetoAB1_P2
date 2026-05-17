package br.ufal.ic.myfood.exceptions;

public class ProdutoMesmoNomeException extends MyFoodException {
    public ProdutoMesmoNomeException() {
        super("Ja existe um produto com esse nome para essa empresa");
    }
}
