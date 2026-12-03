package br.com.recycletech.controller.admin;

import br.com.recycletech.controller.CrudServlet;
import br.com.recycletech.controller.Form;
import br.com.recycletech.dao.BairroDAO;
import br.com.recycletech.model.Bairro;
import br.com.recycletech.model.Opcoes;
import jakarta.servlet.annotation.WebServlet;
import java.util.List;

@WebServlet("/admin/bairros")
public class BairroServlet extends CrudServlet<Bairro> {

    private final BairroDAO dao = new BairroDAO();

    @Override protected String pasta() { return "bairros"; }
    @Override protected String entidade() { return "Bairro"; }
    @Override protected List<Bairro> listar() { return dao.listar(); }
    @Override protected Bairro buscar(int id) { return dao.buscarPorId(id); }
    @Override protected Integer idDe(Bairro o) { return o.getId(); }
    @Override protected void inserir(Bairro o) { dao.inserir(o); }
    @Override protected void atualizar(Bairro o) { dao.atualizar(o); }
    @Override protected void excluir(int id) { dao.excluir(id); }

    @Override
    protected Bairro novo() {
        Bairro b = new Bairro();
        b.setCidade("Mogi das Cruzes");
        b.setUf("SP");
        return b;
    }

    @Override
    protected void preencher(Bairro o, Form f) {
        o.setId(f.inteiro("id", "id"));
        o.setNome(f.obrigatorio("nome", "Nome"));
        o.setRegiao(f.opcao("regiao", "Região", Opcoes.chaves(Opcoes.REGIOES)));
        o.setCidade(f.obrigatorio("cidade", "Cidade"));
        String uf = f.obrigatorio("uf", "UF");
        o.setUf(uf == null ? null : uf.toUpperCase());
        o.setCepInicial(f.str("cepInicial"));
        o.setCepFinal(f.str("cepFinal"));
        o.setPopulacaoEstimada(f.inteiro("populacaoEstimada", "População estimada"));
        o.setObservacao(f.str("observacao"));
        o.setAtivo(f.bool("ativo"));
        if (o.getUf() != null && o.getUf().length() != 2) {
            f.erro("UF deve ter 2 letras.");
        }
    }
}
