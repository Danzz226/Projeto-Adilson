package br.com.recycletech.controller.admin;

import br.com.recycletech.controller.CrudServlet;
import br.com.recycletech.controller.Form;
import br.com.recycletech.dao.BairroDAO;
import br.com.recycletech.dao.DAOException;
import br.com.recycletech.dao.FuncionarioDAO;
import br.com.recycletech.dao.RotaBairroDAO;
import br.com.recycletech.dao.RotaDAO;
import br.com.recycletech.dao.VeiculoDAO;
import br.com.recycletech.model.Opcoes;
import br.com.recycletech.model.Rota;
import br.com.recycletech.model.RotaBairro;
import br.com.recycletech.util.ValidacaoException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Rotas + bairros atendidos (RotaBairro).
 * Selects do form: "veiculos", "motoristas".
 * GET  ?acao=bairros&id=N  -> admin/rotas/bairros.jsp ("rota", "paradas", "bairros")
 * POST acao=addBairro (id, bairroId, ordem, horarioPrevisto, tempoEstimadoMin, distanciaKm, observacao)
 * POST acao=removerBairro (id, rbId)
 */
@WebServlet("/admin/rotas")
public class RotaServlet extends CrudServlet<Rota> {

    private final RotaDAO dao = new RotaDAO();

    @Override protected String pasta() { return "rotas"; }
    @Override protected String entidade() { return "Rota"; }
    @Override protected List<Rota> listar() { return dao.listar(); }
    @Override protected Rota buscar(int id) { return dao.buscarPorId(id); }
    @Override protected Rota novo() { return new Rota(); }
    @Override protected Integer idDe(Rota o) { return o.getId(); }
    @Override protected void inserir(Rota o) { dao.inserir(o); }
    @Override protected void atualizar(Rota o) { dao.atualizar(o); }
    @Override protected void excluir(int id) { dao.excluir(id); }

    @Override
    protected void carregarAuxiliares(HttpServletRequest req) {
        req.setAttribute("veiculos", new VeiculoDAO().listarAtivos());
        req.setAttribute("motoristas", new FuncionarioDAO().listarPorCargo("motorista"));
    }

    @Override
    protected void preencher(Rota o, Form f) {
        o.setId(f.inteiro("id", "id"));
        o.setNome(f.obrigatorio("nome", "Nome"));
        o.setDiaSemana(f.opcao("diaSemana", "Dia da semana", Opcoes.chaves(Opcoes.DIAS_SEMANA)));
        o.setTurno(f.opcao("turno", "Turno", Opcoes.chaves(Opcoes.TURNOS)));
        o.setVeiculoId(f.inteiroObrigatorio("veiculoId", "Veículo"));
        o.setMotoristaId(f.inteiroObrigatorio("motoristaId", "Motorista"));
        o.setHorarioInicio(f.hora("horarioInicio", "Início"));
        o.setHorarioFim(f.hora("horarioFim", "Fim"));
        o.setDistanciaKm(f.decimal("distanciaKm", "Distância"));
        o.setObservacao(f.str("observacao"));
        o.setAtivo(f.bool("ativo"));
        if (o.getHorarioInicio() != null && o.getHorarioFim() != null
                && !o.getHorarioFim().isAfter(o.getHorarioInicio())) {
            f.erro("O horário de fim deve ser depois do início.");
        }
    }

    @Override
    protected boolean acaoGet(String acao, HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (!"bairros".equals(acao)) {
            return false;
        }
        Integer id = idParam(req);
        Rota r = id == null ? null : dao.buscarPorId(id);
        if (r == null) {
            erro(req, "Rota não encontrada.");
            redirect(req, resp, urlLista());
            return true;
        }
        RotaBairroDAO rbDao = new RotaBairroDAO();
        req.setAttribute("rota", r);
        req.setAttribute("paradas", rbDao.listarPorRota(id));
        req.setAttribute("proximaOrdem", rbDao.proximaOrdem(id));
        req.setAttribute("bairros", new BairroDAO().listarAtivos());
        render(req, resp, "admin/rotas/bairros.jsp");
        return true;
    }

    @Override
    protected boolean acaoPost(String acao, HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Integer id = idParam(req);
        if (id == null) {
            return false;
        }
        RotaBairroDAO rbDao = new RotaBairroDAO();
        Form f = new Form(req);
        switch (acao) {
            case "addBairro" -> {
                RotaBairro rb = new RotaBairro();
                rb.setRotaId(id);
                rb.setBairroId(f.inteiroObrigatorio("bairroId", "Bairro"));
                Integer ordem = f.inteiro("ordem", "Ordem");
                rb.setOrdem(ordem == null ? rbDao.proximaOrdem(id) : ordem);
                rb.setHorarioPrevisto(f.hora("horarioPrevisto", "Horário previsto"));
                rb.setTempoEstimadoMin(f.inteiro("tempoEstimadoMin", "Tempo estimado"));
                rb.setDistanciaKm(f.decimal("distanciaKm", "Distância"));
                rb.setObservacao(f.str("observacao"));
                try {
                    f.validar();
                    rbDao.inserir(rb);
                    sucesso(req, "Bairro adicionado à rota.");
                } catch (ValidacaoException e) {
                    erro(req, e.getMessage());
                } catch (DAOException e) {
                    erro(req, e.isViolacaoIntegridade()
                            ? "Bairro já está na rota ou a ordem já está em uso." : e.getMessage());
                }
            }
            case "removerBairro" -> {
                Integer rbId = f.inteiro("rbId", "rbId");
                RotaBairro rb = rbId == null ? null : rbDao.buscarPorId(rbId);
                if (rb != null && rb.getRotaId().equals(id)) {
                    rbDao.excluir(rbId);
                    sucesso(req, "Bairro removido da rota.");
                }
            }
            default -> {
                return false;
            }
        }
        redirect(req, resp, urlLista() + "?acao=bairros&id=" + id);
        return true;
    }
}
