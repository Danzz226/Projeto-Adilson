package br.com.recycletech.controller;

import br.com.recycletech.dao.SolicitanteDAO;
import br.com.recycletech.dao.UsuarioDAO;
import br.com.recycletech.model.Solicitante;
import br.com.recycletech.model.Usuario;
import br.com.recycletech.util.SenhaUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/** Tela "Entrar na conta". View: login.jsp */
@WebServlet("/login")
public class LoginServlet extends BaseServlet {

    private static final int MAX_TENTATIVAS = 5;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Usuario u = usuario(req);
        if (u != null) {
            redirect(req, resp, HomeServlet.painelDo(u));
            return;
        }
        render(req, resp, "login.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String login = req.getParameter("email");
        String senha = req.getParameter("senha");
        req.setAttribute("email", login);

        if (login == null || login.isBlank() || senha == null || senha.isEmpty()) {
            req.setAttribute("erro", "Informe e-mail e senha.");
            render(req, resp, "login.jsp");
            return;
        }

        UsuarioDAO dao = new UsuarioDAO();
        Usuario u = dao.buscarPorLogin(login.trim().toLowerCase());

        if (u != null && u.getTentativasLogin() >= MAX_TENTATIVAS) {
            req.setAttribute("erro", "Conta bloqueada por excesso de tentativas. Procure o administrador.");
            render(req, resp, "login.jsp");
            return;
        }
        if (u == null || !SenhaUtil.verificar(senha, u.getSenhaHash())) {
            if (u != null) {
                dao.registrarFalha(u.getId());
            }
            req.setAttribute("erro", "E-mail ou senha inválidos.");
            render(req, resp, "login.jsp");
            return;
        }
        if (!u.isAtivo()) {
            req.setAttribute("erro", "Usuário desativado.");
            render(req, resp, "login.jsp");
            return;
        }

        dao.registrarAcesso(u.getId());
        u.setSenhaHash(null); // não manter o hash na sessão

        HttpSession sessao = req.getSession(true);
        req.changeSessionId(); // evita fixação de sessão
        sessao.setAttribute(USUARIO_SESSAO, u);
        if ("cidadao".equals(u.getPerfil())) {
            Solicitante s = new SolicitanteDAO().buscarPorUsuario(u.getId());
            sessao.setAttribute(SOLICITANTE_SESSAO, s == null ? null : s.getId());
        }
        redirect(req, resp, HomeServlet.painelDo(u));
    }
}
