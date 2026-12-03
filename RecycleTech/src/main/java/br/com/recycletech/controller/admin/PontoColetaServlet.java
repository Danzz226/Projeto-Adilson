package br.com.recycletech.controller.admin;

import br.com.recycletech.controller.CrudServlet;
import br.com.recycletech.controller.Form;
import br.com.recycletech.dao.BairroDAO;
import br.com.recycletech.dao.DAOException;
import br.com.recycletech.dao.MaterialDAO;
import br.com.recycletech.dao.PontoColetaDAO;
import br.com.recycletech.dao.PontoMaterialDAO;
import br.com.recycletech.model.PontoColeta;
import br.com.recycletech.model.PontoMaterial;
import br.com.recycletech.util.ValidacaoException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Ecopontos + materiais aceitos (PontoMaterial).
 * GET  ?acao=materiais&id=N         -> admin/pontos/materiais.jsp ("ponto", "aceitos", "materiais")
 * POST acao=addMaterial (id, materialId, capacidadeMaxima, quantidadeAtual, aceitaDesde, observacao)
 * POST acao=removerMaterial (id, pmId)
 */
@WebServlet("/admin/pontos")
public class PontoColetaServlet extends CrudServlet<PontoColeta> {

    private final PontoColetaDAO dao = new PontoColetaDAO();

    @Override protected String pasta() { return "pontos"; }
    @Override protected String entidade() { return "Ponto de coleta"; }
    @Override protected List<PontoColeta> listar() { return dao.listar(); }
    @Override protected PontoColeta buscar(int id) { return dao.buscarPorId(id); }
    @Override protected PontoColeta novo() { return new PontoColeta(); }
    @Override protected Integer idDe(PontoColeta o) { return o.getId(); }
    @Override protected void inserir(PontoColeta o) { dao.inserir(o); }
    @Override protected void atualizar(PontoColeta o) { dao.atualizar(o); }
    @Override protected void excluir(int id) { dao.excluir(id); }

    @Override
    protected void carregarAuxiliares(HttpServletRequest req) {
        req.setAttribute("bairros", new BairroDAO().listarAtivos());
    }

    @Override
    protected void preencher(PontoColeta o, Form f) {
        o.setId(f.inteiro("id", "id"));
        o.setBairroId(f.inteiroObrigatorio("bairroId", "Bairro"));
        o.setNome(f.obrigatorio("nome", "Nome"));
        o.setLogradouro(f.obrigatorio("logradouro", "Endereço"));
        o.setNumero(f.str("numero"));
        o.setCep(f.str("cep"));
        o.setTelefone(f.str("telefone"));
        o.setHorarioAbertura(f.horaObrigatoria("horarioAbertura", "Abertura"));
        o.setHorarioFechamento(f.horaObrigatoria("horarioFechamento", "Fechamento"));
        o.setDiasFuncionamento(f.obrigatorio("diasFuncionamento", "Dias de funcionamento"));
        o.setLatitude(f.decimal("latitude", "Latitude"));
        o.setLongitude(f.decimal("longitude", "Longitude"));
        o.setAtivo(f.bool("ativo"));
        if (o.getHorarioAbertura() != null && o.getHorarioFechamento() != null
                && !o.getHorarioFechamento().isAfter(o.getHorarioAbertura())) {
            f.erro("O horário de fechamento deve ser depois da abertura.");
        }
    }

    @Override
    protected boolean acaoGet(String acao, HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (!"materiais".equals(acao)) {
            return false;
        }
        Integer id = idParam(req);
        PontoColeta p = id == null ? null : dao.buscarPorId(id);
        if (p == null) {
            erro(req, "Ponto de coleta não encontrado.");
            redirect(req, resp, urlLista());
            return true;
        }
        req.setAttribute("ponto", p);
        req.setAttribute("aceitos", new PontoMaterialDAO().listarPorPonto(id));
        req.setAttribute("materiais", new MaterialDAO().listarAtivos());
        render(req, resp, "admin/pontos/materiais.jsp");
        return true;
    }

    @Override
    protected boolean acaoPost(String acao, HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Integer id = idParam(req);
        if (id == null) {
            return false;
        }
        PontoMaterialDAO pmDao = new PontoMaterialDAO();
        Form f = new Form(req);
        switch (acao) {
            case "addMaterial" -> {
                PontoMaterial pm = new PontoMaterial();
                pm.setPontoColetaId(id);
                pm.setMaterialId(f.inteiroObrigatorio("materialId", "Material"));
                pm.setCapacidadeMaxima(f.decimal("capacidadeMaxima", "Capacidade máxima"));
                var qtd = f.decimal("quantidadeAtual", "Quantidade atual");
                pm.setQuantidadeAtual(qtd == null ? java.math.BigDecimal.ZERO : qtd);
                pm.setAceitaDesde(f.data("aceitaDesde", "Aceita desde"));
                pm.setObservacao(f.str("observacao"));
                try {
                    f.validar();
                    pmDao.inserir(pm);
                    sucesso(req, "Material adicionado ao ponto.");
                } catch (ValidacaoException e) {
                    erro(req, e.getMessage());
                } catch (DAOException e) {
                    erro(req, e.isViolacaoIntegridade() ? "Este material já está cadastrado no ponto." : e.getMessage());
                }
            }
            case "removerMaterial" -> {
                Integer pmId = f.inteiro("pmId", "pmId");
                PontoMaterial pm = pmId == null ? null : pmDao.buscarPorId(pmId);
                if (pm != null && pm.getPontoColetaId().equals(id)) {
                    pmDao.excluir(pmId);
                    sucesso(req, "Material removido do ponto.");
                }
            }
            default -> {
                return false;
            }
        }
        redirect(req, resp, urlLista() + "?acao=materiais&id=" + id);
        return true;
    }
}
