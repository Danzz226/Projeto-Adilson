package br.com.recycletech.controller.admin;

import br.com.recycletech.controller.CrudServlet;
import br.com.recycletech.controller.Form;
import br.com.recycletech.dao.VeiculoDAO;
import br.com.recycletech.model.Opcoes;
import br.com.recycletech.model.Veiculo;
import jakarta.servlet.annotation.WebServlet;
import java.math.BigDecimal;
import java.time.Year;
import java.util.List;

@WebServlet("/admin/veiculos")
public class VeiculoServlet extends CrudServlet<Veiculo> {

    private final VeiculoDAO dao = new VeiculoDAO();

    @Override protected String pasta() { return "veiculos"; }
    @Override protected String entidade() { return "Veículo"; }
    @Override protected List<Veiculo> listar() { return dao.listar(); }
    @Override protected Veiculo buscar(int id) { return dao.buscarPorId(id); }
    @Override protected Veiculo novo() { return new Veiculo(); }
    @Override protected Integer idDe(Veiculo o) { return o.getId(); }
    @Override protected void inserir(Veiculo o) { dao.inserir(o); }
    @Override protected void atualizar(Veiculo o) { dao.atualizar(o); }
    @Override protected void excluir(int id) { dao.excluir(id); }

    @Override
    protected void preencher(Veiculo o, Form f) {
        o.setId(f.inteiro("id", "id"));
        String placa = f.obrigatorio("placa", "Placa");
        o.setPlaca(placa == null ? null : placa.toUpperCase().replace("-", ""));
        o.setModelo(f.obrigatorio("modelo", "Modelo"));
        o.setMarca(f.obrigatorio("marca", "Marca"));
        o.setAno(f.inteiro("ano", "Ano"));
        o.setTipo(f.opcao("tipo", "Tipo", Opcoes.chaves(Opcoes.TIPOS_VEICULO)));
        o.setCapacidadeKg(f.decimalObrigatorio("capacidadeKg", "Capacidade (kg)"));
        o.setRenavam(f.str("renavam"));
        Integer km = f.inteiro("kmAtual", "Km atual");
        o.setKmAtual(km == null ? 0 : km);
        o.setDataUltimaManutencao(f.data("dataUltimaManutencao", "Última manutenção"));
        o.setAtivo(f.bool("ativo"));
        if (o.getPlaca() != null && !o.getPlaca().matches("[A-Z]{3}[0-9][A-Z0-9][0-9]{2}")) {
            f.erro("Placa inválida (use o formato ABC1234 ou ABC1D23).");
        }
        if (o.getAno() != null && (o.getAno() < 1980 || o.getAno() > Year.now().getValue() + 1)) {
            f.erro("Ano inválido.");
        }
        if (o.getCapacidadeKg() != null && o.getCapacidadeKg().compareTo(BigDecimal.ZERO) <= 0) {
            f.erro("A capacidade deve ser maior que zero.");
        }
    }
}
