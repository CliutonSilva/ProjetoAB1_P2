package br.ufal.ic.myfood.models;
public class Mercado extends Empresa {
    private static final long serialVersionUID = 1L;
    private String tipoMercado, abre, fecha;
    public Mercado() {}
    public Mercado(int id, String nome, String endereco, int donoId, String nomeDono,
                   String abre, String fecha, String tipoMercado) {
        super(id, nome, endereco, "mercado", donoId, nomeDono);
        this.abre = abre; this.fecha = fecha; this.tipoMercado = tipoMercado;
    }
    public String getTipoMercado() { return tipoMercado; } public void setTipoMercado(String t) { this.tipoMercado = t; }
    public String getAbre() { return abre; } public void setAbre(String a) { this.abre = a; }
    public String getFecha() { return fecha; } public void setFecha(String f) { this.fecha = f; }
}
