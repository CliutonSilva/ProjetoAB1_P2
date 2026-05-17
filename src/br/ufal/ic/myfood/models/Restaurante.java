package br.ufal.ic.myfood.models;
public class Restaurante extends Empresa {
    private static final long serialVersionUID = 1L;
    private String tipoCozinha;
    public Restaurante() {}
    public Restaurante(int id, String nome, String endereco, int donoId, String nomeDono, String tipoCozinha) {
        super(id, nome, endereco, "restaurante", donoId, nomeDono);
        this.tipoCozinha = tipoCozinha;
    }
    public String getTipoCozinha() { return tipoCozinha; }
    public void setTipoCozinha(String t) { this.tipoCozinha = t; }
}
