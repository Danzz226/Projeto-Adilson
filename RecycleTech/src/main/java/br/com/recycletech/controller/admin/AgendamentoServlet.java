package br.com.recycletech.controller.admin;

import br.com.recycletech.controller.CrudServlet;
import br.com.recycletech.controller.Form;
import br.com.recycletech.dao.AgendamentoDAO;
import br.com.recycletech.dao.BairroDAO;
import br.com.recycletech.dao.RotaDAO;
import br.com.recycletech.dao.SolicitanteDAO;
import br.com.recycletech.model.Agendamento;
import br.com.recycletech.model.Opcoes;
import br.com.recycletech.util.CodigoUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Agendamentos (visão do operador).
 * GET ?status=pendente filtra a lista.
 * Selects do form: "solicitantes", "rotas", "bairros".
 * POST acao=status (id, status) -> altera somente o status.
 */
@WebServlet("/admin/agendamentos")
public class AgendamentoServlet extends CrudServlet<Agendamento> {

    private final AgendamentoDAO dao = new AgendamentoDAO();

    @Override protected String pasta() { return "agendamentos"; }
    @Override protected String entidade() { return "Agendamento"; }
    @Override protected Agendamento buscar(int id) { return dao.buscarPorId(id); }
    @Override protected Integer idDe(Agendamento o) { return o.getId(); }
    @Override protected void atualizar(Agendamento o) { dao.atualizar(o); }
    @Override protected void excluir(int id) { dao.excluir(id); }

    @Override
    protected List<Agendamento> listar() {
        return dao.listar();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String status = req.getParameter("status");
        if (status != null && Opcoes.STATUS_AGENDAMENTO.containsKey(status) && "listar".equals(acao(req, "listar"))) {
            req.setAttribute("lista", dao.listarPorStatus(status));
            req.setAttribute("filtroStatus", status);
            render(req, resp, "admin/agendamentos/lista.jsp");
            return;
        }
        super.doGet(req, resp);
    }

    @Override
    protected Agendamento novo() {
        Agendamento a = new Agendamento();
        a.setStatus("pendente");
        a.setTurnoPreferido("manha");
        return a;
    }

    @Override
    protected void inserir(Agendamento o) {
        o.setCodigoRastreio(CodigoUtil.codigoRastreio());
        dao.inserir(o);
    }

    @Override
    protected void carregarAuxiliares(HttpServletRequest req) {
        req.setAttribute("solicitantes", new SolicitanteDAO().listar());
        req.setAttribute("rotas", new RotaDAO().listarAtivas());
        req.setAttribute("bairros", new BairroDAO().listarAtivos());
    }

    @Override
    protected void preencher(Agendamento o, Form f) {
        o.setId(f.inteiro("id", "id"));
        o.setCodigoRastreio(f.str("codigoRastreio")); // apenas exibição na edição
        o.setSolicitanteId(f.inteiroObrigatorio("solicitanteId", "Solicitante"));
        o.setRotaId(f.inteiro("rotaId", "Rota"));
        o.setDataAgendada(f.dataObrigatoria("dataAgendada", "Data agendada"));
        o.setTurnoPreferido(f.opcao("turnoPreferido", "Turno", Opcoes.chaves(Opcoes.TURNOS)));
        o.setCep(f.str("cep"));
        o.setLogradouro(f.obrigatorio("logradouro", "Endereço"));
        o.setNumero(f.str("numero"));
        o.setBairroId(f.inteiro("bairroId", "Bairro"));
        o.setDescricaoItens(f.obrigatorio("descricaoItens", "Itens"));
        o.setPesoEstimadoKg(f.decimal("pesoEstimadoKg", "Peso estimado"));
        o.setStatus(f.opcao("status", "Status", Opcoes.chaves(Opcoes.STATUS_AGENDAMENTO)));
        o.setObservacao(f.str("observacao"));
        if ("agendado".equals(o.getStatus()) && o.getRotaId() == null) {
            f.erro("Para marcar como agendado, selecione a rota.");
        }
        if ("concluido".equals(o.getStatus())) {
            f.erro("A conclusão é feita registrando a coleta (menu Coletas).");
        }
    }

    @Override
    protected boolean acaoPost(String acao, HttpServletRequest req, HttpServletResponse resp) throws IOException {
        if (!"status".equals(acao)) {
            return false;
        }
        Integer id = idParam(req);
        String status = req.getParameter("status");
        Agendamento a = id == null ? null : dao.buscarPorId(id);
        if (a == null || !("agendado".equals(status) || "cancelado".equals(status) || "pendente".equals(status))) {
            erro(req, "Alteração de status inválida.");
        } else if ("concluido".equals(a.getStatus())) {
            erro(req, "Agendamento já concluído não pode mudar de status.");
        } else if ("agendado".equals(status) && a.getRotaId() == null) {
            erro(req, "Defina a rota antes de confirmar o agendamento.");
        } else {
            dao.alterarStatus(id, status);
            sucesso(req, "Status alterado para " + Opcoes.STATUS_AGENDAMENTO.get(status) + ".");
        }
        redirect(req, resp, urlLista());
        return true;
    }
}
