package br.ufal.ic.myfood.models;
import java.io.Serializable;

public class Produto implements Serializable {
    private static final long serialVersionUID = 1L;
    private int id, empresaId;
    private String nome, categoria;
    private float valor;

    public Produto() {}
    public Produto(int id, int empresaId, String nome, float valor, String categoria) {
        this.id = id; this.empresaId = empresaId; this.nome = nome;
        this.valor = valor; this.categoria = categoria;
    }
    public int getId() { return id; } public void setId(int i) { this.id = i; }
    public int getEmpresaId() { return empresaId; } public void setEmpresaId(int e) { this.empresaId = e; }
    public String getNome() { return nome; } public void setNome(String n) { this.nome = n; }
    public String getCategoria() { return categoria; } public void setCategoria(String c) { this.categoria = c; }
    public float getValor() { return valor; } public void setValor(float v) { this.valor = v; }
}
