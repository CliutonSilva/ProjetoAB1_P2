package br.ufal.ic.myfood.exceptions;
public class EmpresaMesmoNomeException extends MyFoodException {
    public EmpresaMesmoNomeException() { super("Empresa com esse nome ja existe"); }
}
