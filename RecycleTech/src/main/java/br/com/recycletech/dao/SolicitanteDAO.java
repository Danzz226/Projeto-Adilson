package br.com.recycletech.dao;

import br.com.recycletech.model.Solicitante;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class SolicitanteDAO extends BaseDAO {

    private static final String SELECT
            = "SELECT s.*, b.nome AS bairro_nome FROM solicitante s LEFT JOIN bairro b ON b.id = s.bairro_id ";

    public SolicitanteDAO() {
    }

    public SolicitanteDAO(Connection c) {
        super(c);
    }

    private static Solicitante map(ResultSet rs) throws SQLException {
        Solicitante s = new Solicitante();
        s.setId(rs.getInt("id"));
        s.setUsuarioId(getInt(rs, "usuario_id"));
        s.setTipo(rs.getString("tipo"));
        s.setNome(rs.getString("nome"));
        s.setCpfCnpj(rs.getString("cpf_cnpj"));
        s.setTelefone(rs.getString("telefone"));
        s.setEmail(rs.getString("email"));
        s.setCep(rs.getString("cep"));
        s.setLogradouro(rs.getString("logradouro"));
        s.setNumero(rs.getString("numero"));
        s.setComplemento(rs.getString("complemento"));
        s.setCidade(rs.getString("cidade"));
        s.setBairroId(getInt(rs, "bairro_id"));
        s.setAtivo(rs.getBoolean("ativo"));
        s.setDataCriacao(getDateTime(rs, "data_criacao"));
        s.setBairroNome(rs.getString("bairro_nome"));
        return s;
    }

    public List<Solicitante> listar() {
        return query(SELECT + "ORDER BY s.nome", SolicitanteDAO::map);
    }

    public Solicitante buscarPorId(int id) {
        return queryOne(SELECT + "WHERE s.id = ?", SolicitanteDAO::map, id);
    }

    public Solicitante buscarPorUsuario(int usuarioId) {
        return queryOne(SELECT + "WHERE s.usuario_id = ?", SolicitanteDAO::map, usuarioId);
    }

    public boolean existeDocumento(String cpfCnpj) {
        return queryOne("SELECT 1 FROM solicitante WHERE cpf_cnpj = ?", rs -> true, cpfCnpj) != null;
    }

    public int inserir(Solicitante s) {
        int id = insert("INSERT INTO solicitante (usuario_id, tipo, nome, cpf_cnpj, telefone, email, cep, logradouro, numero, "
                + "complemento, cidade, bairro_id, ativo) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)",
                s.getUsuarioId(), s.getTipo(), s.getNome(), s.getCpfCnpj(), s.getTelefone(), s.getEmail(), s.getCep(),
                s.getLogradouro(), s.getNumero(), s.getComplemento(), s.getCidade(), s.getBairroId(), s.isAtivo());
        s.setId(id);
        return id;
    }

    public void atualizar(Solicitante s) {
        update("UPDATE solicitante SET tipo=?, nome=?, cpf_cnpj=?, telefone=?, email=?, cep=?, logradouro=?, numero=?, "
                + "complemento=?, cidade=?, bairro_id=?, ativo=? WHERE id=?",
                s.getTipo(), s.getNome(), s.getCpfCnpj(), s.getTelefone(), s.getEmail(), s.getCep(), s.getLogradouro(),
                s.getNumero(), s.getComplemento(), s.getCidade(), s.getBairroId(), s.isAtivo(), s.getId());
    }

    public void excluir(int id) {
        update("DELETE FROM solicitante WHERE id=?", id);
    }
}
