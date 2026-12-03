package br.com.recycletech.controller.cidadao;

import br.com.recycletech.controller.BaseServlet;
import br.com.recycletech.dao.AgendamentoDAO;
import br.com.recycletech.model.Agendamento;
import jakarta.servlet.http.HttpServletRequest;

/** Base da área do cidadão: identifica o solicitante logado. */
public abstract class CidadaoServlet extends BaseServlet {

    protected int solicitanteId(HttpServletRequest req) {
        Integer id = (Integer) req.getSession().getAttribute(SOLICITANTE_SESSAO);
        if (id == null) {
            throw new IllegalStateException("Usuário cidadão sem cadastro de solicitante.");
        }
        return id;
    }

    /** Agendamento pelo código, somente se pertencer ao cidadão logado. */
    protected Agendamento agendamentoDoCidadao(HttpServletRequest req, String codigo) {
        if (codigo == null || codigo.isBlank()) {
            return null;
        }
        Agendamento a = new AgendamentoDAO().buscarPorCodigo(codigo.trim().toUpperCase());
        return (a != null && a.getSolicitanteId() == solicitanteId(req)) ? a : null;
    }
}
