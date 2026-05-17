package br.ufal.ic.myfood.controllers;
import br.ufal.ic.myfood.exceptions.*;
import br.ufal.ic.myfood.models.*;
import java.util.*;

public class EmpresaController {
    private Sistema sistema;

    public EmpresaController(Sistema s) { this.sistema = s; }

    private void validarNome(String nome) throws MyFoodException {
        if (nome == null || nome.trim().isEmpty()) throw new NomeEmpresaInvalidoException();
    }
    private void validarEndereco(String end) throws MyFoodException {
        if (end == null || end.trim().isEmpty()) throw new EnderecoEmpresaInvalidoException();
    }
    private void validarTipo(String tipo) throws MyFoodException {
        if (tipo == null || tipo.trim().isEmpty()) throw new TipoEmpresaInvalidoException();
    }
    private void validarDono(Usuario u) throws MyFoodException {
        if (u == null || !u.getTipo().equals("dono")) throw new UsuarioNaoPodeCriarEmpresaException();
    }
    private void validarNomeUnico(String nome, String endereco, int donoId) throws MyFoodException {
        for (Empresa e : sistema.getEmpresas().values()) {
            if (e.getNome().equals(nome)) {
                if (e.getDonoId() != donoId) throw new EmpresaMesmoNomeException();
                if (e.getEndereco().equals(endereco)) throw new EmpresaMesmoNomeLocalException();
            }
        }
    }

    private void validarHorario(String abre, String fecha) throws MyFoodException {
        if (abre == null || fecha == null) throw new HorarioInvalidoException();
        if (!abre.matches("^\\d{2}:\\d{2}$") || !fecha.matches("^\\d{2}:\\d{2}$"))
            throw new FormatoHoraInvalidoException();
        int aH = Integer.parseInt(abre.substring(0, 2));
        int aM = Integer.parseInt(abre.substring(3, 5));
        int fH = Integer.parseInt(fecha.substring(0, 2));
        int fM = Integer.parseInt(fecha.substring(3, 5));
        if (aH > 23 || aM > 59 || fH > 23 || fM > 59) throw new HorarioInvalidoException();
        if (aH > fH || (aH == fH && aM >= fM)) throw new HorarioInvalidoException();
    }

    public int criarRestaurante(String tipoEmpresa, int donoId, String nome, String endereco,
                                 String tipoCozinha) throws MyFoodException {
        validarTipo(tipoEmpresa);
        validarNome(nome);
        validarEndereco(endereco);
        Usuario dono = sistema.getUsuarios().get(donoId);
        validarDono(dono);
        validarNomeUnico(nome, endereco, donoId);
        Restaurante r = new Restaurante(sistema.newEmpresaId(), nome, endereco, donoId, dono.getNome(), tipoCozinha);
        sistema.getEmpresas().put(r.getId(), r);
        return r.getId();
    }

    public int criarMercado(String tipoEmpresa, int donoId, String nome, String endereco,
                             String abre, String fecha, String tipoMercado) throws MyFoodException {
        validarTipo(tipoEmpresa);
        validarNome(nome);
        validarEndereco(endereco);
        validarHorario(abre, fecha);
        if (tipoMercado == null || tipoMercado.trim().isEmpty()) throw new TipoMercadoInvalidoException();
        Usuario dono = sistema.getUsuarios().get(donoId);
        validarDono(dono);
        validarNomeUnico(nome, endereco, donoId);
        Mercado m = new Mercado(sistema.newEmpresaId(), nome, endereco, donoId, dono.getNome(), abre, fecha, tipoMercado);
        sistema.getEmpresas().put(m.getId(), m);
        return m.getId();
    }

    public void alterarFuncionamento(int mercadoId, String abre, String fecha) throws MyFoodException {
        validarHorario(abre, fecha);
        Empresa e = sistema.getEmpresas().get(mercadoId);
        if (e == null || !(e instanceof Mercado)) throw new MercadoInvalidoException();
        Mercado m = (Mercado) e;
        m.setAbre(abre);
        m.setFecha(fecha);
    }

    public int criarFarmacia(String tipoEmpresa, int donoId, String nome, String endereco,
                              boolean aberto24Horas, int numFunc) throws MyFoodException {
        validarTipo(tipoEmpresa);
        validarNome(nome);
        // Farmácia não usa endereco como parâmetro separado mas pode ser vazio quando aberto24h
        Usuario dono = sistema.getUsuarios().get(donoId);
        validarDono(dono);
        // Para farmácia o "endereço" não é parâmetro, mas validamos nome único globalmente
        for (Empresa e : sistema.getEmpresas().values()) {
            if (e.getNome().equals(nome) && e.getDonoId() != donoId) throw new EmpresaMesmoNomeException();
            if (e.getNome().equals(nome) && e.getDonoId() == donoId && e instanceof Farmacia) throw new EmpresaMesmoNomeLocalException();
        }
        Farmacia f = new Farmacia(sistema.newEmpresaId(), nome, "", donoId, dono.getNome(), aberto24Horas, numFunc);
        sistema.getEmpresas().put(f.getId(), f);
        return f.getId();
    }

    public int criarFarmaciaComEndereco(String tipoEmpresa, int donoId, String nome, String endereco,
                                         boolean aberto24Horas, int numFunc) throws MyFoodException {
        validarTipo(tipoEmpresa);
        validarNome(nome);
        validarEndereco(endereco);
        Usuario dono = sistema.getUsuarios().get(donoId);
        validarDono(dono);
        validarNomeUnico(nome, endereco, donoId);
        Farmacia f = new Farmacia(sistema.newEmpresaId(), nome, endereco, donoId, dono.getNome(), aberto24Horas, numFunc);
        sistema.getEmpresas().put(f.getId(), f);
        return f.getId();
    }

    public List<List<String>> getEmpresasDoUsuario(int donoId) throws MyFoodException {
        Usuario u = sistema.getUsuarios().get(donoId);
        if (u == null || !u.getTipo().equals("dono")) throw new UsuarioNaoPodeCriarEmpresaException();
        List<List<String>> result = new ArrayList<>();
        // Manter ordem de criação (id crescente)
        List<Empresa> lista = new ArrayList<>();
        for (Empresa e : sistema.getEmpresas().values())
            if (e.getDonoId() == donoId) lista.add(e);
        lista.sort(Comparator.comparingInt(Empresa::getId));
        for (Empresa e : lista) {
            List<String> par = new ArrayList<>();
            par.add(e.getNome()); par.add(e.getEndereco());
            result.add(par);
        }
        return result;
    }

    public String getAtributo(int empresaId, String atributo) throws MyFoodException {
        Empresa e = sistema.getEmpresas().get(empresaId);
        if (e == null) throw new EmpresaNaoCadastradaException();
        if (atributo == null || atributo.trim().isEmpty()) throw new AtributoInvalidoException();
        switch (atributo) {
            case "nome": return e.getNome();
            case "endereco": return e.getEndereco();
            case "dono": return e.getNomeDono();
            case "tipoCozinha":
                if (e instanceof Restaurante) return ((Restaurante)e).getTipoCozinha();
                throw new AtributoNaoExisteException();
            case "tipoMercado":
                if (e instanceof Mercado) return ((Mercado)e).getTipoMercado();
                throw new AtributoNaoExisteException();
            case "abre":
                if (e instanceof Mercado) return ((Mercado)e).getAbre();
                throw new AtributoNaoExisteException();
            case "fecha":
                if (e instanceof Mercado) return ((Mercado)e).getFecha();
                throw new AtributoNaoExisteException();
            case "aberto24Horas":
                if (e instanceof Farmacia) return String.valueOf(((Farmacia)e).isAberto24Horas());
                throw new AtributoNaoExisteException();
            case "numeroFuncionarios":
                if (e instanceof Farmacia) return String.valueOf(((Farmacia)e).getNumeroFuncionarios());
                throw new AtributoNaoExisteException();
            default: throw new AtributoInvalidoException();
        }
    }

    public int getIdEmpresa(int donoId, String nome, int indice) throws MyFoodException {
        if (nome == null || nome.trim().isEmpty()) throw new NomeEmpresaInvalidoException();
        if (indice < 0) throw new IndiceInvalidoException();
        List<Empresa> encontradas = new ArrayList<>();
        for (Empresa e : sistema.getEmpresas().values())
            if (e.getDonoId() == donoId && e.getNome().equals(nome)) encontradas.add(e);
        if (encontradas.isEmpty()) throw new EmpresaNaoEncontradaException();
        encontradas.sort(Comparator.comparingInt(Empresa::getId));
        if (indice >= encontradas.size()) throw new IndiceMaiorException();
        return encontradas.get(indice).getId();
    }

    public void cadastrarEntregador(int empresaId, int entregadorId) throws MyFoodException {
        Empresa e = sistema.getEmpresas().get(empresaId);
        if (e == null) throw new EmpresaNaoCadastradaException();
        Usuario u = sistema.getUsuarios().get(entregadorId);
        if (u == null || !u.getTipo().equals("entregador")) throw new UsuarioNaoEntregadorException();
        if (e.getEntregadorIds().contains(entregadorId))
            throw new EmpresaMesmoNomeLocalException(); // reutilizando para "ja cadastrado"
        e.getEntregadorIds().add(entregadorId);
    }

    public List<String> getEntregadores(int empresaId) throws MyFoodException {
        Empresa e = sistema.getEmpresas().get(empresaId);
        if (e == null) throw new EmpresaNaoCadastradaException();
        List<String> emails = new ArrayList<>();
        for (int eid : e.getEntregadorIds()) {
            Usuario u = sistema.getUsuarios().get(eid);
            if (u != null) emails.add(u.getEmail());
        }
        return emails;
    }

    public List<List<String>> getEmpresas(int entregadorId) throws MyFoodException {
        Usuario u = sistema.getUsuarios().get(entregadorId);
        if (u == null || !u.getTipo().equals("entregador")) throw new UsuarioNaoEntregadorException();
        List<List<String>> result = new ArrayList<>();
        List<Empresa> lista = new ArrayList<>();
        for (Empresa e : sistema.getEmpresas().values())
            if (e.getEntregadorIds().contains(entregadorId)) lista.add(e);
        lista.sort(Comparator.comparingInt(Empresa::getId));
        for (Empresa e : lista) {
            List<String> par = new ArrayList<>();
            par.add(e.getNome()); par.add(e.getEndereco());
            result.add(par);
        }
        return result;
    }
}
