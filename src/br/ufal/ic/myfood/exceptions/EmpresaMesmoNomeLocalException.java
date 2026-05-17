package br.ufal.ic.myfood.exceptions;
public class EmpresaMesmoNomeLocalException extends MyFoodException {
    public EmpresaMesmoNomeLocalException() { super("Proibido cadastrar duas empresas com o mesmo nome e local"); }
}
