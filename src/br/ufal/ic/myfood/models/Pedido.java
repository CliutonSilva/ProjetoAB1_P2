package br.ufal.ic.myfood.models;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Pedido implements Serializable {
    private static final long serialVersionUID = 1L;
    private int id, clienteId, empresaId;
    private String nomeCliente, nomeEmpresa;
    private String estado; // aberto, preparando, pronto, entregando, entregue
    private List<String> nomeProdutos = new ArrayList<>();
    private float valor;

    public Pedido() {}
    public Pedido(int id, int clienteId, int empresaId, String nomeCliente, String nomeEmpresa) {
        this.id = id; this.clienteId = clienteId; this.empresaId = empresaId;
        this.nomeCliente = nomeCliente; this.nomeEmpresa = nomeEmpresa;
        this.estado = "aberto"; this.valor = 0f;
    }
    public int getId() { return id; } public void setId(int i) { this.id = i; }
    public int getClienteId() { return clienteId; } public void setClienteId(int c) { this.clienteId = c; }
    public int getEmpresaId() { return empresaId; } public void setEmpresaId(int e) { this.empresaId = e; }
    public String getNomeCliente() { return nomeCliente; } public void setNomeCliente(String n) { this.nomeCliente = n; }
    public String getNomeEmpresa() { return nomeEmpresa; } public void setNomeEmpresa(String n) { this.nomeEmpresa = n; }
    public String getEstado() { return estado; } public void setEstado(String e) { this.estado = e; }
    public List<String> getNomeProdutos() { return nomeProdutos; } public void setNomeProdutos(List<String> l) { this.nomeProdutos = l; }
    public float getValor() { return valor; } public void setValor(float v) { this.valor = v; }
}
