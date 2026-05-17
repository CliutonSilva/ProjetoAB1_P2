package br.ufal.ic.myfood.models;
import java.io.Serializable;
import java.util.List;

public class Entrega implements Serializable {
    private static final long serialVersionUID = 1L;
    private int id, pedidoId, entregadorId;
    private String nomeCliente, nomeEmpresa, nomeEntregador, destino;
    private List<String> produtos;

    public Entrega() {}
    public Entrega(int id, int pedidoId, int entregadorId, String nomeCliente,
                   String nomeEmpresa, String nomeEntregador, String destino, List<String> produtos) {
        this.id = id; this.pedidoId = pedidoId; this.entregadorId = entregadorId;
        this.nomeCliente = nomeCliente; this.nomeEmpresa = nomeEmpresa;
        this.nomeEntregador = nomeEntregador; this.destino = destino; this.produtos = produtos;
    }
    public int getId() { return id; } public void setId(int i) { this.id = i; }
    public int getPedidoId() { return pedidoId; } public void setPedidoId(int p) { this.pedidoId = p; }
    public int getEntregadorId() { return entregadorId; } public void setEntregadorId(int e) { this.entregadorId = e; }
    public String getNomeCliente() { return nomeCliente; } public void setNomeCliente(String n) { this.nomeCliente = n; }
    public String getNomeEmpresa() { return nomeEmpresa; } public void setNomeEmpresa(String n) { this.nomeEmpresa = n; }
    public String getNomeEntregador() { return nomeEntregador; } public void setNomeEntregador(String n) { this.nomeEntregador = n; }
    public String getDestino() { return destino; } public void setDestino(String d) { this.destino = d; }
    public List<String> getProdutos() { return produtos; } public void setProdutos(List<String> p) { this.produtos = p; }
}
