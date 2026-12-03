package br.com.recycletech.dao;

import br.com.recycletech.model.Usuario;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class UsuarioDAO extends BaseDAO {

    public UsuarioDAO() {
    }

    public UsuarioDAO(Connection c) {
        super(c);
    }

    private static Usuario map(ResultSet rs) throws SQLException {
        Usuario u = new Usuario();
        u.setId(rs.getInt("id"));
        u.setLogin(rs.getString("login"));
        u.setSenhaHash(rs.getString("senha_hash"));
        u.setPerfil(rs.getString("perfil"));
        u.setNomeExibicao(rs.getString("nome_exibicao"));
        u.setAtivo(rs.getBoolean("ativo"));
        u.setTentativasLogin(rs.getInt("tentativas_login"));
        u.setUltimoAcesso(getDateTime(rs, "ultimo_acesso"));
        u.setDataCriacao(getDateTime(rs, "data_criacao"));
        u.setDataAtualizacao(getDateTime(rs, "data_atualizacao"));
        return u;
    }

    public List<Usuario> listar() {
        return query("SELECT * FROM usuario ORDER BY perfil, nome_exibicao", UsuarioDAO::map);
    }

    public Usuario buscarPorId(int id) {
        return queryOne("SELECT * FROM usuario WHERE id = ?", UsuarioDAO::map, id);
    }

    public Usuario buscarPorLogin(String login) {
        return queryOne("SELECT * FROM usuario WHERE login = ?", UsuarioDAO::map, login);
    }

    public int inserir(Usuario u) {
        int id = insert("INSERT INTO usuario (login, senha_hash, perfil, nome_exibicao, ativo) VALUES (?,?,?,?,?)",
                u.getLogin(), u.getSenhaHash(), u.getPerfil(), u.getNomeExibicao(), u.isAtivo());
        u.setId(id);
        return id;
    }

    /** Atualiza dados cadastrais e desbloqueia o login (a senha é alterada em alterarSenha). */
    public void atualizar(Usuario u) {
        update("UPDATE usuario SET login=?, perfil=?, nome_exibicao=?, ativo=?, tentativas_login=0 WHERE id=?",
                u.getLogin(), u.getPerfil(), u.getNomeExibicao(), u.isAtivo(), u.getId());
    }

    public void alterarSenha(int id, String senhaHash) {
        update("UPDATE usuario SET senha_hash=?, tentativas_login=0 WHERE id=?", senhaHash, id);
    }

    public void registrarAcesso(int id) {
        update("UPDATE usuario SET ultimo_acesso=NOW(), tentativas_login=0 WHERE id=?", id);
    }

    public void registrarFalha(int id) {
        update("UPDATE usuario SET tentativas_login = tentativas_login + 1 WHERE id=?", id);
    }

    public void excluir(int id) {
        update("DELETE FROM usuario WHERE id=?", id);
    }
}
