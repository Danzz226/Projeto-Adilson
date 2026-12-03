package br.com.recycletech.controller.admin;

import br.com.recycletech.controller.CrudServlet;
import br.com.recycletech.controller.Form;
import br.com.recycletech.dao.MaterialDAO;
import br.com.recycletech.model.Material;
import br.com.recycletech.model.Opcoes;
import jakarta.servlet.annotation.WebServlet;
import java.util.List;

@WebServlet("/admin/materiais")
public class MaterialServlet extends CrudServlet<Material> {

    private final MaterialDAO dao = new MaterialDAO();

    @Override protected String pasta() { return "materiais"; }
    @Override protected String entidade() { return "Material"; }
    @Override protected List<Material> listar() { return dao.listar(); }
    @Override protected Material buscar(int id) { return dao.buscarPorId(id); }
    @Override protected Material novo() { return new Material(); }
    @Override protected Integer idDe(Material o) { return o.getId(); }
    @Override protected void inserir(Material o) { dao.inserir(o); }
    @Override protected void atualizar(Material o) { dao.atualizar(o); }
    @Override protected void excluir(int id) { dao.excluir(id); }

    @Override
    protected void preencher(Material o, Form f) {
        o.setId(f.inteiro("id", "id"));
        String codigo = f.obrigatorio("codigo", "Código");
        o.setCodigo(codigo == null ? null : codigo.toUpperCase());
        o.setNome(f.obrigatorio("nome", "Nome"));
        o.setCategoria(f.opcao("categoria", "Categoria", Opcoes.chaves(Opcoes.CATEGORIAS)));
        o.setUnidadeMedida(f.opcao("unidadeMedida", "Unidade de medida", Opcoes.chaves(Opcoes.UNIDADES)));
        o.setDescricao(f.str("descricao"));
        o.setPerigoso(f.bool("perigoso"));
        o.setInstrucoesDescarte(f.str("instrucoesDescarte"));
        o.setValorReferenciaKg(f.decimal("valorReferenciaKg", "Valor de referência"));
        o.setAtivo(f.bool("ativo"));
    }
}
