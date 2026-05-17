package br.ufal.ic.myfood.controllers;
import br.ufal.ic.myfood.exceptions.*;
import br.ufal.ic.myfood.models.*;
import java.util.*;

public class ProdutoController {
    private Sistema sistema;

    public ProdutoController(Sistema s) { this.sistema = s; }

    public int criarProduto(int empresaId, String nome, float valor, String categoria) throws MyFoodException {
        if (nome == null || nome.trim().isEmpty()) throw new NomeInvalidoException();
        if (valor < 0) throw new ValorInvalidoException();
        if (categoria == null || categoria.trim().isEmpty()) throw new CategoriaInvalidaException();
        Empresa e = sistema.getEmpresas().get(empresaId);
        if (e == null) throw new EmpresaNaoCadastradaException();
        for (int pid : e.getProdutoIds()) {
            Produto p = sistema.getProdutos().get(pid);
            if (p != null && p.getNome().equals(nome)) throw new ProdutoMesmoNomeException();
        }
        Produto p = new Produto(sistema.newProdutoId(), empresaId, nome, valor, categoria);
        sistema.getProdutos().put(p.getId(), p);
        e.getProdutoIds().add(p.getId());
        return p.getId();
    }

    public void editarProduto(int produtoId, String nome, float valor, String categoria) throws MyFoodException {
        if (nome == null || nome.trim().isEmpty()) throw new NomeInvalidoException();
        if (valor < 0) throw new ValorInvalidoException();
        if (categoria == null || categoria.trim().isEmpty()) throw new CategoriaInvalidaException();
        Produto p = sistema.getProdutos().get(produtoId);
        if (p == null) throw new ProdutoNaoCadastradoException();
        p.setNome(nome); p.setValor(valor); p.setCategoria(categoria);
    }

    public String getProduto(String nome, int empresaId, String atributo) throws MyFoodException {
        if (nome == null || nome.trim().isEmpty()) throw new NomeInvalidoException();
        for (Produto p : sistema.getProdutos().values()) {
            if (p.getEmpresaId() == empresaId && p.getNome().equals(nome)) {
                switch (atributo) {
                    case "nome": return p.getNome();
                    case "valor": return String.format(Locale.US, "%.2f", p.getValor());
                    case "categoria": return p.getCategoria();
                    case "empresa": return sistema.getEmpresas().get(empresaId).getNome();
                    case "": throw new AtributoInvalidoException();
                    default: throw new AtributoNaoExisteException();
                }
            }
        }
        throw new ProdutoNaoEncontradoException();
    }

    public List<String> listarProdutos(int empresaId) throws MyFoodException {
        Empresa e = sistema.getEmpresas().get(empresaId);
        if (e == null) throw new EmpresaNaoEncontradaListaException();
        List<String> nomes = new ArrayList<>();
        for (int pid : e.getProdutoIds()) {
            Produto p = sistema.getProdutos().get(pid);
            if (p != null) nomes.add(p.getNome());
        }
        return nomes;
    }
}
