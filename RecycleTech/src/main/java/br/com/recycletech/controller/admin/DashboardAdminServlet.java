package br.com.recycletech.controller.admin;

import br.com.recycletech.controller.BaseServlet;
import br.com.recycletech.dao.AgendamentoDAO;
import br.com.recycletech.dao.DashboardDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/** Painel administrativo. View: admin/dashboard.jsp ("resumo", "pesoPorCategoria", "pendentes"). */
@WebServlet("/admin/dashboard")
public class DashboardAdminServlet extends BaseServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        DashboardDAO dao = new DashboardDAO();
        req.setAttribute("resumo", dao.resumoGeral());
        req.setAttribute("pesoPorCategoria", dao.pesoPorCategoria());
        req.setAttribute("pendentes", new AgendamentoDAO().listarPorStatus("pendente"));
        render(req, resp, "admin/dashboard.jsp");
    }
}
