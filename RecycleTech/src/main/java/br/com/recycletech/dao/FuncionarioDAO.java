package br.com.recycletech.dao;

import br.com.recycletech.model.Funcionario;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class FuncionarioDAO extends BaseDAO {

    private static final String SELECT
            = "SELECT f.*, u.login AS usuario_login FROM funcionario f LEFT JOIN usuario u ON u.id = f.usuario_id ";

    private static Funcionario map(ResultSet rs) throws SQLException {
        Funcionario f = new Funcionario();
        f.setId(rs.getInt("id"));
        f.setUsuarioId(getInt(rs, "usuario_id"));
        f.setNome(rs.getString("nome"));
        f.setCpf(rs.getString("cpf"));
        f.setTelefone(rs.getString("telefone"));
        f.setEmail(rs.getString("email"));
        f.setCargo(rs.getString("cargo"));
        f.setCnh(rs.getString("cnh"));
        f.setDataAdmissao(getDate(rs, "data_admissao"));
        f.setSalario(getDec(rs, "salario"));
        f.setAtivo(rs.getBoolean("ativo"));
        f.setDataCriacao(getDateTime(rs, "data_criacao"));
        f.setUsuarioLogin(rs.getString("usuario_login"));
        return f;
    }

    public List<Funcionario> listar() {
        return query(SELECT + "ORDER BY f.nome", FuncionarioDAO::map);
    }

    public List<Funcionario> listarPorCargo(String cargo) {
        return query(SELECT + "WHERE f.cargo = ? AND f.ativo ORDER BY f.nome", FuncionarioDAO::map, cargo);
    }

    public List<Funcionario> listarAtivos() {
        return query(SELECT + "WHERE f.ativo ORDER BY f.nome", FuncionarioDAO::map);
    }

    public Funcionario buscarPorId(int id) {
        return queryOne(SELECT + "WHERE f.id = ?", FuncionarioDAO::map, id);
    }

    public Funcionario buscarPorUsuario(int usuarioId) {
        return queryOne(SELECT + "WHERE f.usuario_id = ?", FuncionarioDAO::map, usuarioId);
    }

    public int inserir(Funcionario f) {
        int id = insert("INSERT INTO funcionario (usuario_id, nome, cpf, telefone, email, cargo, cnh, data_admissao, salario, ativo) "
                + "VALUES (?,?,?,?,?,?,?,?,?,?)",
                f.getUsuarioId(), f.getNome(), f.getCpf(), f.getTelefone(), f.getEmail(), f.getCargo(),
                f.getCnh(), f.getDataAdmissao(), f.getSalario(), f.isAtivo());
        f.setId(id);
        return id;
    }

    public void atualizar(Funcionario f) {
        update("UPDATE funcionario SET usuario_id=?, nome=?, cpf=?, telefone=?, email=?, cargo=?, cnh=?, "
                + "data_admissao=?, salario=?, ativo=? WHERE id=?",
                f.getUsuarioId(), f.getNome(), f.getCpf(), f.getTelefone(), f.getEmail(), f.getCargo(),
                f.getCnh(), f.getDataAdmissao(), f.getSalario(), f.isAtivo(), f.getId());
    }

    public void excluir(int id) {
        update("DELETE FROM funcionario WHERE id=?", id);
    }
}
