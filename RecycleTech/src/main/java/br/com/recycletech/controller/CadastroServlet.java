package br.com.recycletech.controller;

import br.com.recycletech.dao.BairroDAO;
import br.com.recycletech.dao.DAOException;
import br.com.recycletech.model.Solicitante;
import br.com.recycletech.service.CadastroService;
import br.com.recycletech.util.ValidacaoException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Tela "Criar conta de cidadão". View: cadastro.jsp
 * Campos: nome, cpf, telefone, email, cep, cidade, bairroId, logradouro, numero, senha, confirmarSenha
 */
@WebServlet("/cadastro")
public class CadastroServlet extends BaseServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        mostrar(req, resp, new Solicitante());
    }

    private void mostrar(HttpServletRequest req, HttpServletResponse resp, Solicitante s)
            throws ServletException, IOException {
        req.setAttribute("obj", s);
        req.setAttribute("bairros", new BairroDAO().listarAtivos());
        render(req, resp, "cadastro.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Form f = new Form(req);
        Solicitante s = new Solicitante();
        s.setNome(f.obrigatorio("nome", "Nome completo"));
        s.setCpfCnpj(f.obrigatorio("cpf", "CPF"));
        s.setTelefone(f.str("telefone"));
        String email = f.obrigatorio("email", "E-mail");
        s.setEmail(email == null ? null : email.toLowerCase());
        s.setCep(f.str("cep"));
        s.setCidade(f.obrigatorio("cidade", "Cidade"));
        s.setBairroId(f.inteiro("bairroId", "Bairro"));
        s.setLogradouro(f.obrigatorio("logradouro", "Rua"));
        s.setNumero(f.obrigatorio("numero", "Número"));
        s.setComplemento(f.str("complemento"));
        try {
            f.validar();
            new CadastroService().cadastrarCidadao(s, req.getParameter("senha"), req.getParameter("confirmarSenha"));
            sucesso(req, "Conta criada com sucesso! Faça login para continuar.");
            redirect(req, resp, "/login");
        } catch (ValidacaoException e) {
            req.setAttribute("erro", e.getMessage());
            mostrar(req, resp, s);
        } catch (DAOException e) {
            req.setAttribute("erro", "Não foi possível criar a conta: " + e.getMessage());
            mostrar(req, resp, s);
        }
    }
}
