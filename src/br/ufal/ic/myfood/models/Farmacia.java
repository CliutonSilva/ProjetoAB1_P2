package br.ufal.ic.myfood.models;
public class Farmacia extends Empresa {
    private static final long serialVersionUID = 1L;
    private boolean aberto24Horas;
    private int numeroFuncionarios;
    public Farmacia() {}
    public Farmacia(int id, String nome, String endereco, int donoId, String nomeDono,
                    boolean aberto24Horas, int numeroFuncionarios) {
        super(id, nome, endereco, "farmacia", donoId, nomeDono);
        this.aberto24Horas = aberto24Horas; this.numeroFuncionarios = numeroFuncionarios;
    }
    public boolean isAberto24Horas() { return aberto24Horas; } public void setAberto24Horas(boolean a) { this.aberto24Horas = a; }
    public int getNumeroFuncionarios() { return numeroFuncionarios; } public void setNumeroFuncionarios(int n) { this.numeroFuncionarios = n; }
}
