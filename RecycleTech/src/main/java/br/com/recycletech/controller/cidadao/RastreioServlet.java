package br.com.recycletech.controller.cidadao;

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
 * "Rastrear descarte". View: cidadao/rastrear.jsp
 * GET ?codigo=RTxxxxxxxx -> atributos "agendamento" e "coleta" (se já coletado)
 */
@WebServlet("/cidadao/rastrear")
public class RastreioServlet extends CidadaoServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String codigo = req.getParameter("codigo");
        if (codigo != null && !codigo.isBlank()) {
            req.setAttribute("codigo", codigo.trim().toUpperCase());
            Agendamento a = agendamentoDoCidadao(req, codigo);
            if (a == null) {
                req.setAttribute("erro", "Nenhuma solicitação sua foi encontrada com este código.");
            } else {
                req.setAttribute("agendamento", a);
                Coleta c = new ColetaDAO().buscarPorAgendamento(a.getId());
                if (c != null) {
                    c.setItens(new ItemColetaDAO().listarPorColeta(c.getId()));
                    req.setAttribute("coleta", c);
                }
            }
        }
        render(req, resp, "cidadao/rastrear.jsp");
    }
}
