package br.ufal.ic.myfood.controllers;
import br.ufal.ic.myfood.exceptions.*;
import br.ufal.ic.myfood.models.*;
import java.util.*;

public class EntregaController {
    private Sistema sistema;

    public EntregaController(Sistema s) { this.sistema = s; }

    public int obterPedido(int entregadorId) throws MyFoodException {
        Usuario u = sistema.getUsuarios().get(entregadorId);
        if (u == null || !u.getTipo().equals("entregador")) throw new UsuarioNaoEntregadorException();

        // Coletar empresas do entregador
        Set<Integer> empresasDoEntregador = new HashSet<>();
        for (Empresa e : sistema.getEmpresas().values())
            if (e.getEntregadorIds().contains(entregadorId)) empresasDoEntregador.add(e.getId());
        if (empresasDoEntregador.isEmpty()) throw new EntregadorSemEmpresaException();

        // Coletar pedidos prontos das empresas do entregador
        List<Pedido> farmacias = new ArrayList<>();
        List<Pedido> outros = new ArrayList<>();
        for (Pedido p : sistema.getPedidos().values()) {
            if (!p.getEstado().equals("pronto")) continue;
            if (!empresasDoEntregador.contains(p.getEmpresaId())) continue;
            Empresa emp = sistema.getEmpresas().get(p.getEmpresaId());
            if (emp instanceof Farmacia) farmacias.add(p);
            else outros.add(p);
        }
        farmacias.sort(Comparator.comparingInt(Pedido::getId));
        outros.sort(Comparator.comparingInt(Pedido::getId));

        List<Pedido> todos = new ArrayList<>();
        todos.addAll(farmacias); todos.addAll(outros);
        if (todos.isEmpty()) throw new SemPedidoParaEntregaException();
        return todos.get(0).getId();
    }

    public int criarEntrega(int pedidoId, int entregadorId, String destino) throws MyFoodException {
        Pedido p = sistema.getPedidos().get(pedidoId);
        if (p == null || !p.getEstado().equals("pronto")) throw new PedidoNaoProntoEntregaException();

        // Validar entregador
        Usuario u = sistema.getUsuarios().get(entregadorId);
        if (u == null || !u.getTipo().equals("entregador")) throw new EntregadorInvalidoException();

        // Verificar se entregador já tem entrega ativa
        for (Entrega e : sistema.getEntregas().values()) {
            Pedido ep = sistema.getPedidos().get(e.getPedidoId());
            if (e.getEntregadorId() == entregadorId && ep != null && ep.getEstado().equals("entregando"))
                throw new EntregadorEmEntregaException();
        }

        // Verificar se entregador pertence à empresa do pedido
        Empresa emp = sistema.getEmpresas().get(p.getEmpresaId());
        if (emp == null || !emp.getEntregadorIds().contains(entregadorId))
            throw new EntregadorInvalidoException();

        // Destino: usa endereço do cliente se null/vazio
        String dest = (destino == null || destino.trim().isEmpty())
            ? sistema.getUsuarios().get(p.getClienteId()).getEndereco()
            : destino;

        Entrega entrega = new Entrega(sistema.newEntregaId(), pedidoId, entregadorId,
            p.getNomeCliente(), p.getNomeEmpresa(), u.getNome(), dest,
            new ArrayList<>(p.getNomeProdutos()));
        sistema.getEntregas().put(entrega.getId(), entrega);
        p.setEstado("entregando");
        return entrega.getId();
    }

    public String getEntrega(int entregaId, String atributo) throws MyFoodException {
        if (atributo == null || atributo.trim().isEmpty()) throw new AtributoInvalidoException();
        Entrega e = sistema.getEntregas().get(entregaId);
        if (e == null) throw new EntregaNaoEncontradaException();
        switch (atributo) {
            case "cliente": return e.getNomeCliente();
            case "empresa": return e.getNomeEmpresa();
            case "pedido": return String.valueOf(e.getPedidoId());
            case "entregador": return e.getNomeEntregador();
            case "destino": return e.getDestino();
            case "produtos": return formatLista(e.getProdutos());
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

    public int getIdEntrega(int pedidoId) throws MyFoodException {
        for (Entrega e : sistema.getEntregas().values())
            if (e.getPedidoId() == pedidoId) return e.getId();
        throw new EntregaNaoEncontradaException();
    }

    public void entregar(int entregaId) throws MyFoodException {
        Entrega e = sistema.getEntregas().get(entregaId);
        if (e == null) throw new NadaParaEntregarException();
        Pedido p = sistema.getPedidos().get(e.getPedidoId());
        if (p == null || !p.getEstado().equals("entregando")) throw new NadaParaEntregarException();
        p.setEstado("entregue");
    }
}
