package br.ufal.ic.myfood.controllers;
import br.ufal.ic.myfood.exceptions.*;
import br.ufal.ic.myfood.models.*;
import java.util.*;

public class PedidoController {
    private Sistema sistema;

    public PedidoController(Sistema s) { this.sistema = s; }

    public int criarPedido(int clienteId, int empresaId) throws MyFoodException {
        Usuario u = sistema.getUsuarios().get(clienteId);
        if (u == null) throw new UsuarioNaoCadastradoException();
        if (u.getTipo().equals("dono")) throw new DonaNaoPodeFazerPedidoException();
        Empresa e = sistema.getEmpresas().get(empresaId);
        if (e == null) throw new EmpresaNaoCadastradaException();
        // Verificar pedido aberto para mesma empresa
        for (Pedido p : sistema.getPedidos().values())
            if (p.getClienteId() == clienteId && p.getEmpresaId() == empresaId && p.getEstado().equals("aberto"))
                throw new DoisPedidosAbertosException();
        Pedido pedido = new Pedido(sistema.newPedidoId(), clienteId, empresaId, u.getNome(), e.getNome());
        sistema.getPedidos().put(pedido.getId(), pedido);
        e.getPedidoIds().add(pedido.getId());
        return pedido.getId();
    }

    public void adicionarProduto(int pedidoId, int produtoId) throws MyFoodException {
        Pedido pedido = sistema.getPedidos().get(pedidoId);
        if (pedido == null) throw new PedidoEmAbertoException();
        if (!pedido.getEstado().equals("aberto")) throw new PedidoFechadoAddException();
        Produto produto = sistema.getProdutos().get(produtoId);
        if (produto == null) throw new ProdutoNaoEncontradoException();
        if (produto.getEmpresaId() != pedido.getEmpresaId()) throw new ProdutoOutraEmpresaException();
        pedido.getNomeProdutos().add(produto.getNome());
        pedido.setValor(pedido.getValor() + produto.getValor());
    }

    public String getPedidos(int pedidoId, String atributo) throws MyFoodException {
        if (atributo == null || atributo.trim().isEmpty()) throw new AtributoInvalidoException();
        Pedido p = sistema.getPedidos().get(pedidoId);
        if (p == null) throw new PedidoNaoEncontradoException();
        switch (atributo) {
            case "cliente": return p.getNomeCliente();
            case "empresa": return p.getNomeEmpresa();
            case "estado": return p.getEstado();
            case "produtos": return formatLista(p.getNomeProdutos());
            case "valor": return String.format("%.2f", p.getValor()).replace(",", ".");
            default: throw new AtributoNaoExisteException();
        }
    }

    private String formatLista(List<String> lista) {
        StringBuilder sb = new StringBuilder("{[");
        for (int i = 0; i < lista.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(lista.get(i));
        }
        sb.append("]}");
        return sb.toString();
    }

    public void fecharPedido(int pedidoId) throws MyFoodException {
        Pedido p = sistema.getPedidos().get(pedidoId);
        if (p == null) throw new PedidoNaoEncontradoException();
        p.setEstado("preparando");
    }

    public void removerProduto(int pedidoId, String nomeProduto) throws MyFoodException {
        if (nomeProduto == null || nomeProduto.trim().isEmpty()) throw new ProdutoInvalidoException();
        Pedido p = sistema.getPedidos().get(pedidoId);
        if (p == null) throw new PedidoNaoEncontradoException();
        if (!p.getEstado().equals("aberto")) throw new PedidoFechadoRemoveException();
        List<String> prods = p.getNomeProdutos();
        int idx = prods.indexOf(nomeProduto);
        if (idx < 0) throw new ProdutoNaoEncontradoException();
        prods.remove(idx);
        // Recalcular valor
        float novoValor = 0f;
        for (Produto prod : sistema.getProdutos().values())
            if (prod.getEmpresaId() == p.getEmpresaId())
                for (String nome : prods)
                    if (nome.equals(prod.getNome())) novoValor += prod.getValor();
        // Abordagem correta: somar por ocorrência
        novoValor = 0f;
        for (String nome : prods) {
            for (Produto prod : sistema.getProdutos().values()) {
                if (prod.getEmpresaId() == p.getEmpresaId() && prod.getNome().equals(nome)) {
                    novoValor += prod.getValor();
                    break;
                }
            }
        }
        p.setValor(novoValor);
    }

    public int getNumeroPedido(int clienteId, int empresaId, int indice) throws MyFoodException {
        List<Pedido> lista = new ArrayList<>();
        for (Pedido p : sistema.getPedidos().values())
            if (p.getClienteId() == clienteId && p.getEmpresaId() == empresaId) lista.add(p);
        lista.sort(Comparator.comparingInt(Pedido::getId));
        if (indice >= lista.size()) throw new IndiceMaiorException();
        return lista.get(indice).getId();
    }

    public void liberarPedido(int pedidoId) throws MyFoodException {
        Pedido p = sistema.getPedidos().get(pedidoId);
        if (p == null) throw new PedidoNaoEncontradoException();
        if (p.getEstado().equals("pronto")) throw new PedidoJaLiberadoException();
        if (!p.getEstado().equals("preparando")) throw new PedidoNaoProntoPrepException();
        p.setEstado("pronto");
    }
}
