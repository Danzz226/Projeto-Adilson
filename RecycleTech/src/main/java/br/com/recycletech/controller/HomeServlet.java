package br.com.recycletech.controller;

import br.com.recycletech.model.Usuario;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/** Raiz da aplicação: envia para o painel do perfil ou para o login. */
@WebServlet("")
public class HomeServlet extends BaseServlet {

    static String painelDo(Usuario u) {
        return "cidadao".equals(u.getPerfil()) ? "/cidadao/dashboard" : "/admin/dashboard";
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Usuario u = usuario(req);
        redirect(req, resp, u == null ? "/login" : painelDo(u));
    }
}
