package br.ufal.ic.myfood.exceptions;
public class ProdutoOutraEmpresaException extends MyFoodException {
    public ProdutoOutraEmpresaException() { super("O produto nao pertence a essa empresa"); }
}
