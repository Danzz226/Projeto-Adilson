package br.com.recycletech.controller.admin;

import br.com.recycletech.controller.CrudServlet;
import br.com.recycletech.controller.Form;
import br.com.recycletech.dao.FuncionarioDAO;
import br.com.recycletech.dao.UsuarioDAO;
import br.com.recycletech.model.Funcionario;
import br.com.recycletech.model.Opcoes;
import br.com.recycletech.util.Validador;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

/** Funcionários (somente admin). Select auxiliar: "usuarios" (perfis admin/operador). */
@WebServlet("/admin/funcionarios")
public class FuncionarioServlet extends CrudServlet<Funcionario> {

    private final FuncionarioDAO dao = new FuncionarioDAO();

    @Override protected String pasta() { return "funcionarios"; }
    @Override protected String entidade() { return "Funcionário"; }
    @Override protected List<Funcionario> listar() { return dao.listar(); }
    @Override protected Funcionario buscar(int id) { return dao.buscarPorId(id); }
    @Override protected Funcionario novo() { return new Funcionario(); }
    @Override protected Integer idDe(Funcionario o) { return o.getId(); }
    @Override protected void inserir(Funcionario o) { dao.inserir(o); }
    @Override protected void atualizar(Funcionario o) { dao.atualizar(o); }
    @Override protected void excluir(int id) { dao.excluir(id); }

    @Override
    protected void carregarAuxiliares(HttpServletRequest req) {
        req.setAttribute("usuarios", new UsuarioDAO().listar().stream()
                .filter(u -> !"cidadao".equals(u.getPerfil())).toList());
    }

    @Override
    protected void preencher(Funcionario o, Form f) {
        o.setId(f.inteiro("id", "id"));
        o.setUsuarioId(f.inteiro("usuarioId", "Usuário"));
        o.setNome(f.obrigatorio("nome", "Nome"));
        o.setCpf(f.obrigatorio("cpf", "CPF"));
        o.setTelefone(f.str("telefone"));
        o.setEmail(f.str("email"));
        o.setCargo(f.opcao("cargo", "Cargo", Opcoes.chaves(Opcoes.CARGOS)));
        o.setCnh(f.str("cnh"));
        o.setDataAdmissao(f.dataObrigatoria("dataAdmissao", "Data de admissão"));
        o.setSalario(f.decimal("salario", "Salário"));
        o.setAtivo(f.bool("ativo"));
        if (o.getCpf() != null && !Validador.cpf(o.getCpf())) {
            f.erro("CPF inválido.");
        }
        if ("motorista".equals(o.getCargo()) && o.getCnh() == null) {
            f.erro("Motoristas precisam ter CNH informada.");
        }
    }
}
