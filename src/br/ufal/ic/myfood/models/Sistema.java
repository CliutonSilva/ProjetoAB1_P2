package br.ufal.ic.myfood.models;
import java.io.Serializable;
import java.util.*;

public class Sistema implements Serializable {
    private static final long serialVersionUID = 1L;
    private Map<Integer, Usuario> usuarios = new HashMap<>();
    private Map<Integer, Empresa> empresas = new HashMap<>();
    private Map<Integer, Produto> produtos = new HashMap<>();
    private Map<Integer, Pedido> pedidos = new HashMap<>();
    private Map<Integer, Entrega> entregas = new HashMap<>();
    private int nextUserId = 1, nextEmpresaId = 1, nextProdutoId = 1;
    private int nextPedidoId = 1, nextEntregaId = 1;

    public Map<Integer, Usuario> getUsuarios() { return usuarios; }
    public void setUsuarios(Map<Integer, Usuario> m) { this.usuarios = m; }
    public Map<Integer, Empresa> getEmpresas() { return empresas; }
    public void setEmpresas(Map<Integer, Empresa> m) { this.empresas = m; }
    public Map<Integer, Produto> getProdutos() { return produtos; }
    public void setProdutos(Map<Integer, Produto> m) { this.produtos = m; }
    public Map<Integer, Pedido> getPedidos() { return pedidos; }
    public void setPedidos(Map<Integer, Pedido> m) { this.pedidos = m; }
    public Map<Integer, Entrega> getEntregas() { return entregas; }
    public void setEntregas(Map<Integer, Entrega> m) { this.entregas = m; }
    public int getNextUserId() { return nextUserId; } public void setNextUserId(int n) { this.nextUserId = n; }
    public int getNextEmpresaId() { return nextEmpresaId; } public void setNextEmpresaId(int n) { this.nextEmpresaId = n; }
    public int getNextProdutoId() { return nextProdutoId; } public void setNextProdutoId(int n) { this.nextProdutoId = n; }
    public int getNextPedidoId() { return nextPedidoId; } public void setNextPedidoId(int n) { this.nextPedidoId = n; }
    public int getNextEntregaId() { return nextEntregaId; } public void setNextEntregaId(int n) { this.nextEntregaId = n; }

    public int newUserId() { return nextUserId++; }
    public int newEmpresaId() { return nextEmpresaId++; }
    public int newProdutoId() { return nextProdutoId++; }
    public int newPedidoId() { return nextPedidoId++; }
    public int newEntregaId() { return nextEntregaId++; }
}
