package br.com.recycletech.controller.cidadao;

import br.com.recycletech.controller.Form;
import br.com.recycletech.dao.AgendamentoDAO;
import br.com.recycletech.dao.BairroDAO;
import br.com.recycletech.dao.SolicitanteDAO;
import br.com.recycletech.model.Agendamento;
import br.com.recycletech.model.Opcoes;
import br.com.recycletech.model.Solicitante;
import br.com.recycletech.util.CodigoUtil;
import br.com.recycletech.util.ValidacaoException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * "Novas solicitações" do cidadão.
 * GET  (padrão)      -> cidadao/solicitacoes.jsp     ("lista")
 * GET  ?acao=nova    -> cidadao/solicitacao-form.jsp ("obj", "bairros")
 * POST acao=salvar   -> cria agendamento (status pendente) com código de rastreio
 * POST acao=cancelar -> cancela (id) se ainda pendente/agendado
 */
@WebServlet("/cidadao/solicitacoes")
public class SolicitacaoServlet extends CidadaoServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if ("nova".equals(acao(req, "listar"))) {
            Solicitante s = new SolicitanteDAO().buscarPorId(solicitanteId(req));
            Agendamento a = new Agendamento();
            // endereço do cadastro como sugestão
            a.setCep(s.getCep());
            a.setLogradouro(s.getLogradouro());
            a.setNumero(s.getNumero());
            a.setBairroId(s.getBairroId());
            a.setDataAgendada(LocalDate.now().plusDays(2));
            a.setTurnoPreferido("manha");
            mostrarFormulario(req, resp, a);
            return;
        }
        req.setAttribute("lista", new AgendamentoDAO().listarPorSolicitante(solicitanteId(req)));
        render(req, resp, "cidadao/solicitacoes.jsp");
    }

    private void mostrarFormulario(HttpServletRequest req, HttpServletResponse resp, Agendamento a)
            throws ServletException, IOException {
        req.setAttribute("obj", a);
        req.setAttribute("bairros", new BairroDAO().listarAtivos());
        render(req, resp, "cidadao/solicitacao-form.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String acao = acao(req, "salvar");
        if ("cancelar".equals(acao)) {
            Integer id = idParam(req);
            if (id != null && new AgendamentoDAO().cancelarDoSolicitante(id, solicitanteId(req))) {
                sucesso(req, "Solicitação cancelada.");
            } else {
                erro(req, "Não foi possível cancelar esta solicitação.");
            }
            redirect(req, resp, "/cidadao/solicitacoes");
            return;
        }

        Form f = new Form(req);
        Agendamento a = new Agendamento();
        a.setSolicitanteId(solicitanteId(req));
        a.setDataAgendada(f.dataObrigatoria("dataAgendada", "Data desejada"));
        a.setTurnoPreferido(f.opcao("turnoPreferido", "Turno", Opcoes.chaves(Opcoes.TURNOS)));
        a.setCep(f.str("cep"));
        a.setLogradouro(f.obrigatorio("logradouro", "Rua"));
        a.setNumero(f.str("numero"));
        a.setBairroId(f.inteiroObrigatorio("bairroId", "Bairro"));
        a.setDescricaoItens(f.obrigatorio("descricaoItens", "Itens para descarte"));
        a.setPesoEstimadoKg(f.decimal("pesoEstimadoKg", "Peso estimado"));
        a.setObservacao(f.str("observacao"));

        if (a.getDataAgendada() != null && !a.getDataAgendada().isAfter(LocalDate.now())) {
            f.erro("A data desejada deve ser a partir de amanhã.");
        }
        if (a.getPesoEstimadoKg() != null && a.getPesoEstimadoKg().compareTo(BigDecimal.ZERO) <= 0) {
            f.erro("O peso estimado deve ser maior que zero.");
        }
        try {
            f.validar();
            a.setCodigoRastreio(CodigoUtil.codigoRastreio());
            a.setStatus("pendente");
            new AgendamentoDAO().inserir(a);
            sucesso(req, "Solicitação registrada! Código de rastreio: " + a.getCodigoRastreio());
            redirect(req, resp, "/cidadao/solicitacoes");
        } catch (ValidacaoException e) {
            req.setAttribute("erro", e.getMessage());
            mostrarFormulario(req, resp, a);
        }
    }
}
