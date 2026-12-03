package br.com.recycletech.service;

import br.com.recycletech.dao.DAOException;
import br.com.recycletech.dao.SolicitanteDAO;
import br.com.recycletech.dao.UsuarioDAO;
import br.com.recycletech.model.Solicitante;
import br.com.recycletech.model.Usuario;
import br.com.recycletech.util.Conexao;
import br.com.recycletech.util.SenhaUtil;
import br.com.recycletech.util.ValidacaoException;
import br.com.recycletech.util.Validador;
import java.sql.Connection;
import java.sql.SQLException;

/** Cadastro do cidadão: cria Usuario + Solicitante na mesma transação. */
public class CadastroService {

    public static final int SENHA_MINIMA = 8;

    public Usuario cadastrarCidadao(Solicitante s, String senha, String confirmacao) throws ValidacaoException {
        if (senha == null || senha.length() < SENHA_MINIMA) {
            throw new ValidacaoException("A senha deve ter no mínimo " + SENHA_MINIMA + " caracteres.");
        }
        if (!senha.equals(confirmacao)) {
            throw new ValidacaoException("As senhas não coincidem.");
        }
        if (!Validador.email(s.getEmail())) {
            throw new ValidacaoException("E-mail inválido.");
        }
        if (!Validador.cpf(s.getCpfCnpj())) {
            throw new ValidacaoException("CPF inválido.");
        }
        if (new UsuarioDAO().buscarPorLogin(s.getEmail()) != null) {
            throw new ValidacaoException("Já existe uma conta com este e-mail.");
        }
        if (new SolicitanteDAO().existeDocumento(s.getCpfCnpj())) {
            throw new ValidacaoException("Já existe um cadastro com este CPF.");
        }

        Usuario u = new Usuario();
        u.setLogin(s.getEmail());
        u.setSenhaHash(SenhaUtil.gerarHash(senha));
        u.setPerfil("cidadao");
        u.setNomeExibicao(s.getNome());

        try (Connection c = Conexao.getConnection()) {
            c.setAutoCommit(false);
            try {
                new UsuarioDAO(c).inserir(u);
                s.setUsuarioId(u.getId());
                s.setTipo("PF");
                new SolicitanteDAO(c).inserir(s);
                c.commit();
                return u;
            } catch (DAOException e) {
                c.rollback();
                if (e.isViolacaoIntegridade()) {
                    throw new ValidacaoException("E-mail ou CPF já cadastrado.");
                }
                throw e;
            }
        } catch (SQLException e) {
            throw new DAOException(e.getMessage(), e);
        }
    }
}
