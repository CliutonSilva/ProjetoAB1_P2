package br.ufal.ic.myfood.models;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Empresa implements Serializable {
    private static final long serialVersionUID = 1L;
    private int id;
    private String nome, endereco, tipo;
    private int donoId;
    private String nomeDono;
    private List<Integer> produtoIds = new ArrayList<>();
    private List<Integer> pedidoIds = new ArrayList<>();
    private List<Integer> entregadorIds = new ArrayList<>();

    public Empresa() {}
    public Empresa(int id, String nome, String endereco, String tipo, int donoId, String nomeDono) {
        this.id = id; this.nome = nome; this.endereco = endereco;
        this.tipo = tipo; this.donoId = donoId; this.nomeDono = nomeDono;
    }

    public int getId() { return id; } public void setId(int id) { this.id = id; }
    public String getNome() { return nome; } public void setNome(String n) { this.nome = n; }
    public String getEndereco() { return endereco; } public void setEndereco(String e) { this.endereco = e; }
    public String getTipo() { return tipo; } public void setTipo(String t) { this.tipo = t; }
    public int getDonoId() { return donoId; } public void setDonoId(int d) { this.donoId = d; }
    public String getNomeDono() { return nomeDono; } public void setNomeDono(String n) { this.nomeDono = n; }
    public List<Integer> getProdutoIds() { return produtoIds; } public void setProdutoIds(List<Integer> l) { this.produtoIds = l; }
    public List<Integer> getPedidoIds() { return pedidoIds; } public void setPedidoIds(List<Integer> l) { this.pedidoIds = l; }
    public List<Integer> getEntregadorIds() { return entregadorIds; } public void setEntregadorIds(List<Integer> l) { this.entregadorIds = l; }
}
