package br.com.recycletech.controller.admin;

import br.com.recycletech.controller.CrudServlet;
import br.com.recycletech.controller.Form;
import br.com.recycletech.dao.BairroDAO;
import br.com.recycletech.dao.SolicitanteDAO;
import br.com.recycletech.model.Opcoes;
import br.com.recycletech.model.Solicitante;
import br.com.recycletech.util.Validador;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

/** Solicitantes (cidadãos e empresas). Select auxiliar: "bairros". */
@WebServlet("/admin/solicitantes")
public class SolicitanteServlet extends CrudServlet<Solicitante> {

    private final SolicitanteDAO dao = new SolicitanteDAO();

    @Override protected String pasta() { return "solicitantes"; }
    @Override protected String entidade() { return "Solicitante"; }
    @Override protected List<Solicitante> listar() { return dao.listar(); }
    @Override protected Solicitante buscar(int id) { return dao.buscarPorId(id); }
    @Override protected Integer idDe(Solicitante o) { return o.getId(); }
    @Override protected void inserir(Solicitante o) { dao.inserir(o); }
    @Override protected void atualizar(Solicitante o) { dao.atualizar(o); }
    @Override protected void excluir(int id) { dao.excluir(id); }

    @Override
    protected Solicitante novo() {
        Solicitante s = new Solicitante();
        s.setTipo("PF");
        s.setCidade("Mogi das Cruzes");
        return s;
    }

    @Override
    protected void carregarAuxiliares(HttpServletRequest req) {
        req.setAttribute("bairros", new BairroDAO().listarAtivos());
    }

    @Override
    protected void preencher(Solicitante o, Form f) {
        o.setId(f.inteiro("id", "id"));
        o.setTipo(f.opcao("tipo", "Tipo", Opcoes.chaves(Opcoes.TIPOS_SOLICITANTE)));
        o.setNome(f.obrigatorio("nome", "Nome / Razão social"));
        o.setCpfCnpj(f.obrigatorio("cpfCnpj", "CPF/CNPJ"));
        o.setTelefone(f.str("telefone"));
        o.setEmail(f.str("email"));
        o.setCep(f.str("cep"));
        o.setLogradouro(f.str("logradouro"));
        o.setNumero(f.str("numero"));
        o.setComplemento(f.str("complemento"));
        o.setCidade(f.str("cidade"));
        o.setBairroId(f.inteiro("bairroId", "Bairro"));
        o.setAtivo(f.bool("ativo"));
        if (o.getCpfCnpj() != null) {
            boolean ok = "PJ".equals(o.getTipo()) ? Validador.cnpj(o.getCpfCnpj()) : Validador.cpf(o.getCpfCnpj());
            if (!ok) {
                f.erro("PJ".equals(o.getTipo()) ? "CNPJ inválido." : "CPF inválido.");
            }
        }
        if (o.getEmail() != null && !Validador.email(o.getEmail())) {
            f.erro("E-mail inválido.");
        }
    }
}
