package br.ufal.ic.myfood.exceptions;
public class EntregadorSemEmpresaException extends MyFoodException {
    public EntregadorSemEmpresaException() { super("Entregador nao estar em nenhuma empresa."); }
}
