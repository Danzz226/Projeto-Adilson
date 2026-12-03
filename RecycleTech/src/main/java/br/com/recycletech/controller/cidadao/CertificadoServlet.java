package br.com.recycletech.controller.cidadao;

import br.com.recycletech.dao.AgendamentoDAO;
import br.com.recycletech.dao.ColetaDAO;
import br.com.recycletech.dao.ItemColetaDAO;
import br.com.recycletech.model.Agendamento;
import br.com.recycletech.model.Coleta;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * "Meus certificados".
 * GET            -> cidadao/certificados.jsp ("lista")
 * GET ?codigo=X  -> cidadao/certificado.jsp  ("coleta" com itens, "agendamento") — versão para impressão
 */
@WebServlet("/cidadao/certificados")
public class CertificadoServlet extends CidadaoServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int sid = solicitanteId(req);
        String codigo = req.getParameter("codigo");
        if (codigo == null || codigo.isBlank()) {
            req.setAttribute("lista", new ColetaDAO().listarCertificadosPorSolicitante(sid));
            render(req, resp, "cidadao/certificados.jsp");
            return;
        }
        Coleta c = new ColetaDAO().buscarPorCertificado(codigo.trim().toUpperCase());
        Agendamento a = (c == null || c.getAgendamentoId() == null) ? null
                : new AgendamentoDAO().buscarPorId(c.getAgendamentoId());
        if (a == null || a.getSolicitanteId() != sid) {
            erro(req, "Certificado não encontrado.");
            redirect(req, resp, "/cidadao/certificados");
            return;
        }
        c.setItens(new ItemColetaDAO().listarPorColeta(c.getId()));
        req.setAttribute("coleta", c);
        req.setAttribute("agendamento", a);
        render(req, resp, "cidadao/certificado.jsp");
    }
}
