package br.ufal.ic.myfood.controllers;
import br.ufal.ic.myfood.exceptions.*;
import br.ufal.ic.myfood.models.*;

public class UsuarioController {
    private Sistema sistema;

    public UsuarioController(Sistema s) { this.sistema = s; }

    private void validar(String valor, MyFoodException ex) throws MyFoodException {
        if (valor == null || valor.trim().isEmpty()) throw ex;
    }

    public void criarCliente(String nome, String email, String senha, String endereco) throws MyFoodException {
        validar(nome, new NomeInvalidoException());
        validar(email, new EmailInvalidoException());
        if (!email.contains("@")) throw new EmailInvalidoException();
        validar(senha, new SenhaInvalidaException());
        validar(endereco, new EnderecoInvalidoException());
        for (Usuario u : sistema.getUsuarios().values())
            if (u.getEmail().equals(email)) throw new EmailJaExisteException();
        Usuario u = new Usuario(sistema.newUserId(), nome, email, senha, endereco, "cliente");
        sistema.getUsuarios().put(u.getId(), u);
    }

    public void criarDono(String nome, String email, String senha, String endereco, String cpf) throws MyFoodException {
        validar(nome, new NomeInvalidoException());
        validar(email, new EmailInvalidoException());
        if (!email.contains("@")) throw new EmailInvalidoException();
        validar(senha, new SenhaInvalidaException());
        validar(endereco, new EnderecoInvalidoException());
        if (cpf == null || !cpf.matches("^\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}$")) throw new CpfInvalidoException();
        for (Usuario u : sistema.getUsuarios().values())
            if (u.getEmail().equals(email)) throw new EmailJaExisteException();
        Usuario u = new Usuario(sistema.newUserId(), nome, email, senha, endereco, "dono");
        u.setCpf(cpf);
        sistema.getUsuarios().put(u.getId(), u);
    }

    public void criarEntregador(String nome, String email, String senha, String endereco,
                                 String veiculo, String placa) throws MyFoodException {
        validar(nome, new NomeInvalidoException());
        validar(email, new EmailInvalidoException());
        if (!email.contains("@")) throw new EmailInvalidoException();
        validar(senha, new SenhaInvalidaException());
        validar(endereco, new EnderecoInvalidoException());
        validar(veiculo, new VeiculoInvalidoException());
        validar(placa, new PlacaInvalidaException());
        for (Usuario u : sistema.getUsuarios().values()) {
            if (placa.equals(u.getPlaca())) throw new PlacaInvalidaException();
        }
        for (Usuario u : sistema.getUsuarios().values()) {
            if (u.getEmail().equals(email)) throw new EmailJaExisteException();
        }
        Usuario u = new Usuario(sistema.newUserId(), nome, email, senha, endereco, "entregador");
        u.setVeiculo(veiculo); u.setPlaca(placa);
        sistema.getUsuarios().put(u.getId(), u);
    }

    public int login(String email, String senha) throws MyFoodException {
        if (email == null || email.trim().isEmpty() || senha == null || senha.trim().isEmpty())
            throw new LoginInvalidoException();
        for (Usuario u : sistema.getUsuarios().values())
            if (u.getEmail().equals(email) && u.getSenha().equals(senha))
                return u.getId();
        throw new LoginInvalidoException();
    }

    public String getAtributo(int id, String atributo) throws MyFoodException {
        Usuario u = sistema.getUsuarios().get(id);
        if (u == null) throw new UsuarioNaoCadastradoException();
        switch (atributo) {
            case "nome": return u.getNome();
            case "email": return u.getEmail();
            case "senha": return u.getSenha();
            case "endereco": return u.getEndereco();
            case "veiculo": return u.getVeiculo() != null ? u.getVeiculo() : "";
            case "placa": return u.getPlaca() != null ? u.getPlaca() : "";
            case "cpf": return u.getCpf() != null ? u.getCpf() : "";
            default: throw new AtributoInvalidoException();
        }
    }
}
