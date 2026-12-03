package br.com.recycletech.controller;

import br.com.recycletech.model.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/** Utilidades comuns aos servlets: renderização de JSP, redirecionamento e mensagens flash. */
public abstract class BaseServlet extends HttpServlet {

    public static final String VIEWS = "/WEB-INF/views/";
    public static final String USUARIO_SESSAO = "usuarioLogado";
    public static final String SOLICITANTE_SESSAO = "solicitanteId";

    protected void render(HttpServletRequest req, HttpServletResponse resp, String view)
            throws ServletException, IOException {
        moverFlash(req, "flashSucesso", "sucesso");
        moverFlash(req, "flashErro", "erro");
        req.getRequestDispatcher(VIEWS + view).forward(req, resp);
    }

    protected void redirect(HttpServletRequest req, HttpServletResponse resp, String caminho) throws IOException {
        resp.sendRedirect(req.getContextPath() + caminho);
    }

    protected void sucesso(HttpServletRequest req, String msg) {
        req.getSession().setAttribute("flashSucesso", msg);
    }

    protected void erro(HttpServletRequest req, String msg) {
        req.getSession().setAttribute("flashErro", msg);
    }

    /** Mensagens flash sobrevivem a um redirect e são exibidas uma única vez. */
    private void moverFlash(HttpServletRequest req, String chaveSessao, String chaveRequest) {
        HttpSession s = req.getSession(false);
        if (s != null && s.getAttribute(chaveSessao) != null && req.getAttribute(chaveRequest) == null) {
            req.setAttribute(chaveRequest, s.getAttribute(chaveSessao));
            s.removeAttribute(chaveSessao);
        }
    }

    protected Usuario usuario(HttpServletRequest req) {
        HttpSession s = req.getSession(false);
        return s == null ? null : (Usuario) s.getAttribute(USUARIO_SESSAO);
    }

    protected Integer idParam(HttpServletRequest req) {
        try {
            return Integer.valueOf(req.getParameter("id"));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    protected static String acao(HttpServletRequest req, String padrao) {
        String a = req.getParameter("acao");
        return (a == null || a.isBlank()) ? padrao : a;
    }
}
