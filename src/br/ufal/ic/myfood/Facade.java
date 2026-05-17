package br.ufal.ic.myfood;
import br.ufal.ic.myfood.controllers.*;
import br.ufal.ic.myfood.exceptions.*;
import br.ufal.ic.myfood.models.*;
import java.beans.XMLDecoder;
import java.beans.XMLEncoder;
import java.io.*;
import java.util.List;

public class Facade {
    private Sistema sistema;
    private UsuarioController usuarioCtrl;
    private EmpresaController empresaCtrl;
    private ProdutoController produtoCtrl;
    private PedidoController pedidoCtrl;
    private EntregaController entregaCtrl;
    private static final String ARQUIVO = "dados.xml";

    public Facade() {
        carregar();
    }

    private void carregar() {
        File f = new File(ARQUIVO);
        if (f.exists()) {
            try (XMLDecoder dec = new XMLDecoder(new BufferedInputStream(new FileInputStream(f)))) {
                sistema = (Sistema) dec.readObject();
            } catch (Exception e) {
                sistema = new Sistema();
            }
        } else {
            sistema = new Sistema();
        }
        inicializarControllers();
    }

    private void inicializarControllers() {
        usuarioCtrl = new UsuarioController(sistema);
        empresaCtrl = new EmpresaController(sistema);
        produtoCtrl = new ProdutoController(sistema);
        pedidoCtrl = new PedidoController(sistema);
        entregaCtrl = new EntregaController(sistema);
    }

    public void zerarSistema() {
        sistema = new Sistema();
        inicializarControllers();
        new File(ARQUIVO).delete();
    }

    public void encerrarSistema() {
        try (XMLEncoder enc = new XMLEncoder(new BufferedOutputStream(new FileOutputStream(ARQUIVO)))) {
            enc.writeObject(sistema);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =================== USUÁRIO ===================

    public void criarUsuario(String nome, String email, String senha, String endereco) throws MyFoodException {
        usuarioCtrl.criarCliente(nome, email, senha, endereco);
    }

    public void criarUsuario(String nome, String email, String senha, String endereco, String extra) throws MyFoodException {
        // extra pode ser cpf (dono) — heurística: cpf tem formato com pontos/hífen ou é alfanumérico
        usuarioCtrl.criarDono(nome, email, senha, endereco, extra);
    }

    public void criarUsuario(String nome, String email, String senha, String endereco,
                              String veiculo, String placa) throws MyFoodException {
        usuarioCtrl.criarEntregador(nome, email, senha, endereco, veiculo, placa);
    }

    public int login(String email, String senha) throws MyFoodException {
        return usuarioCtrl.login(email, senha);
    }

    public String getAtributoUsuario(int id, String atributo) throws MyFoodException {
        return usuarioCtrl.getAtributo(id, atributo);
    }

    // =================== EMPRESA ===================

    public int criarEmpresa(String tipoEmpresa, int dono, String nome, String endereco,
                             String tipoCozinha) throws MyFoodException {
        if (tipoEmpresa != null && tipoEmpresa.equals("restaurante"))
            return empresaCtrl.criarRestaurante(tipoEmpresa, dono, nome, endereco, tipoCozinha);
        throw new TipoEmpresaInvalidoException();
    }

    public int criarEmpresa(String tipoEmpresa, int dono, String nome, String endereco,
                             String abre, String fecha, String tipoMercado) throws MyFoodException {
        if (tipoEmpresa != null && tipoEmpresa.equals("mercado"))
            return empresaCtrl.criarMercado(tipoEmpresa, dono, nome, endereco, abre, fecha, tipoMercado);
        throw new TipoEmpresaInvalidoException();
    }

    public void alterarFuncionamento(int mercado, String abre, String fecha) throws MyFoodException {
        empresaCtrl.alterarFuncionamento(mercado, abre, fecha);
    }

    public int criarEmpresa(String tipoEmpresa, int dono, String nome, String endereco,
                             boolean aberto24Horas, int numeroFuncionarios) throws MyFoodException {
        if (tipoEmpresa != null && tipoEmpresa.equals("farmacia"))
            return empresaCtrl.criarFarmaciaComEndereco(tipoEmpresa, dono, nome, endereco, aberto24Horas, numeroFuncionarios);
        throw new TipoEmpresaInvalidoException();
    }

    // public int criarEmpresa(String tipoEmpresa, int dono, String nome,
    //                          boolean aberto24Horas, int numeroFuncionarios) throws MyFoodException {
    //     if (tipoEmpresa != null && tipoEmpresa.equals("farmacia"))
    //         return empresaCtrl.criarFarmacia(tipoEmpresa, dono, nome, "", aberto24Horas, numeroFuncionarios);
    //     throw new TipoEmpresaInvalidoException();
    // }

    public String getEmpresasDoUsuario(int idDono) throws MyFoodException {
        return "{" + empresaCtrl.getEmpresasDoUsuario(idDono).toString() + "}";
    }

    public String getAtributoEmpresa(int empresa, String atributo) throws MyFoodException {
        return empresaCtrl.getAtributo(empresa, atributo);
    }

    public int getIdEmpresa(int idDono, String nome, int indice) throws MyFoodException {
        return empresaCtrl.getIdEmpresa(idDono, nome, indice);
    }

    // =================== PRODUTO ===================

    public int criarProduto(int empresa, String nome, float valor, String categoria) throws MyFoodException {
        return produtoCtrl.criarProduto(empresa, nome, valor, categoria);
    }

    public void editarProduto(int produto, String nome, float valor, String categoria) throws MyFoodException {
        produtoCtrl.editarProduto(produto, nome, valor, categoria);
    }

    public String getProduto(String nome, int empresa, String atributo) throws MyFoodException {
        return produtoCtrl.getProduto(nome, empresa, atributo);
    }

    public String listarProdutos(int empresa) throws MyFoodException {
        return "{" + produtoCtrl.listarProdutos(empresa).toString() + "}";
    }

    // =================== PEDIDO ===================

    public int criarPedido(int cliente, int empresa) throws MyFoodException {
        return pedidoCtrl.criarPedido(cliente, empresa);
    }

    public void adicionarProduto(int numero, int produto) throws MyFoodException {
        pedidoCtrl.adicionarProduto(numero, produto);
    }

    public String getPedidos(int numero, String atributo) throws MyFoodException {
        return pedidoCtrl.getPedidos(numero, atributo);
    }

    public void fecharPedido(int numero) throws MyFoodException {
        pedidoCtrl.fecharPedido(numero);
    }

    public void removerProduto(int pedido, String produto) throws MyFoodException {
        pedidoCtrl.removerProduto(pedido, produto);
    }

    public int getNumeroPedido(int cliente, int empresa, int indice) throws MyFoodException {
        return pedidoCtrl.getNumeroPedido(cliente, empresa, indice);
    }

    public void liberarPedido(int numero) throws MyFoodException {
        pedidoCtrl.liberarPedido(numero);
    }

    // =================== ENTREGADOR ===================

    public void cadastrarEntregador(int empresa, int entregador) throws MyFoodException {
        empresaCtrl.cadastrarEntregador(empresa, entregador);
    }

    public String getEntregadores(int empresa) throws MyFoodException {
        return "{" + empresaCtrl.getEntregadores(empresa).toString() + "}";
    }

    public String getEmpresas(int entregador) throws MyFoodException {
        return "{" + empresaCtrl.getEmpresas(entregador).toString() + "}";
    }

    // =================== ENTREGA ===================

    public int obterPedido(int entregador) throws MyFoodException {
        return entregaCtrl.obterPedido(entregador);
    }

    public int criarEntrega(int pedido, int entregador, String destino) throws MyFoodException {
        return entregaCtrl.criarEntrega(pedido, entregador, destino);
    }

    public String getEntrega(int id, String atributo) throws MyFoodException {
        return entregaCtrl.getEntrega(id, atributo);
    }

    public int getIdEntrega(int pedido) throws MyFoodException {
        return entregaCtrl.getIdEntrega(pedido);
    }

    public void entregar(int entrega) throws MyFoodException {
        entregaCtrl.entregar(entrega);
    }
}
