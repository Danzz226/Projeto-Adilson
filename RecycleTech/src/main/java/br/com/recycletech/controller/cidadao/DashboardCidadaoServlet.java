package br.com.recycletech.controller.cidadao;

import br.com.recycletech.dao.AgendamentoDAO;
import br.com.recycletech.dao.DashboardDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/** Painel do cidadão. View: cidadao/dashboard.jsp (atributos "resumo", "solicitacoes"). */
@WebServlet("/cidadao/dashboard")
public class DashboardCidadaoServlet extends CidadaoServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int sid = solicitanteId(req);
        req.setAttribute("resumo", new DashboardDAO().resumoSolicitante(sid));
        var lista = new AgendamentoDAO().listarPorSolicitante(sid);
        req.setAttribute("solicitacoes", lista.subList(0, Math.min(5, lista.size())));
        render(req, resp, "cidadao/dashboard.jsp");
    }
}
