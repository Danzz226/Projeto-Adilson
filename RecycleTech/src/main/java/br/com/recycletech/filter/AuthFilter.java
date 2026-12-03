package br.com.recycletech.filter;

import br.com.recycletech.controller.BaseServlet;
import br.com.recycletech.model.Usuario;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Controle de acesso por perfil:
 *   /admin/*                      -> admin ou operador
 *   /admin/usuarios, /funcionarios -> somente admin
 *   /cidadao/*                    -> cidadão
 */
@WebFilter({"/admin/*", "/cidadao/*"})
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        HttpSession s = req.getSession(false);
        Usuario u = s == null ? null : (Usuario) s.getAttribute(BaseServlet.USUARIO_SESSAO);
        if (u == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String caminho = req.getServletPath();
        String perfil = u.getPerfil();
        boolean permitido;
        if (caminho.startsWith("/admin/usuarios") || caminho.startsWith("/admin/funcionarios")) {
            permitido = "admin".equals(perfil);
        } else if (caminho.startsWith("/admin")) {
            permitido = "admin".equals(perfil) || "operador".equals(perfil);
        } else {
            permitido = "cidadao".equals(perfil);
        }
        if (!permitido) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Acesso não permitido para o seu perfil.");
            return;
        }

        // páginas autenticadas não ficam em cache (botão "voltar" após sair)
        resp.setHeader("Cache-Control", "no-store, no-cache, must-revalidate");
        resp.setHeader("Pragma", "no-cache");
        chain.doFilter(request, response);
    }
}
