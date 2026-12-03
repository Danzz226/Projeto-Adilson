package br.com.recycletech.controller.admin;

import br.com.recycletech.controller.CrudServlet;
import br.com.recycletech.controller.Form;
import br.com.recycletech.dao.UsuarioDAO;
import br.com.recycletech.model.Opcoes;
import br.com.recycletech.model.Usuario;
import br.com.recycletech.service.CadastroService;
import br.com.recycletech.util.SenhaUtil;
import br.com.recycletech.util.ValidacaoException;
import br.com.recycletech.util.Validador;
import java.util.List;

/** Usuários (somente admin). Campos: id, login, senha, perfil, nomeExibicao, ativo. */
@jakarta.servlet.annotation.WebServlet("/admin/usuarios")
public class UsuarioServlet extends CrudServlet<Usuario> {

    private final UsuarioDAO dao = new UsuarioDAO();

    @Override protected String pasta() { return "usuarios"; }
    @Override protected String entidade() { return "Usuário"; }
    @Override protected List<Usuario> listar() { return dao.listar(); }
    @Override protected Usuario buscar(int id) { return dao.buscarPorId(id); }
    @Override protected Usuario novo() { return new Usuario(); }
    @Override protected Integer idDe(Usuario u) { return u.getId(); }
    @Override protected void excluir(int id) { dao.excluir(id); }

    @Override
    protected void preencher(Usuario u, Form f) {
        u.setId(f.inteiro("id", "id"));
        String login = f.obrigatorio("login", "E-mail (login)");
        u.setLogin(login == null ? null : login.toLowerCase());
        u.setNomeExibicao(f.obrigatorio("nomeExibicao", "Nome"));
        u.setPerfil(f.opcao("perfil", "Perfil", Opcoes.chaves(Opcoes.PERFIS)));
        u.setAtivo(f.bool("ativo"));
        if (login != null && !Validador.email(login)) {
            f.erro("E-mail inválido.");
        }
        String senha = f.str("senha");
        if (u.getId() == null && senha == null) {
            f.erro("Informe a senha do novo usuário.");
        }
        if (senha != null && senha.length() < CadastroService.SENHA_MINIMA) {
            f.erro("A senha deve ter no mínimo " + CadastroService.SENHA_MINIMA + " caracteres.");
        }
        u.setSenhaHash(senha == null ? null : SenhaUtil.gerarHash(senha));
    }

    @Override
    protected void inserir(Usuario u) {
        dao.inserir(u);
    }

    @Override
    protected void atualizar(Usuario u) throws ValidacaoException {
        dao.atualizar(u);
        if (u.getSenhaHash() != null) { // senha em branco = mantém a atual
            dao.alterarSenha(u.getId(), u.getSenhaHash());
        }
    }
}
