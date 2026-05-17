package br.ufal.ic.myfood.exceptions;

public class ProdutoNaoCadastradoException extends MyFoodException {
    public ProdutoNaoCadastradoException() {
        super("Produto nao cadastrado");
    }
}
