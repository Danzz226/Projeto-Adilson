package br.com.recycletech.controller.admin;

import br.com.recycletech.controller.CrudServlet;
import br.com.recycletech.controller.Form;
import br.com.recycletech.dao.AgendamentoDAO;
import br.com.recycletech.dao.ColetaDAO;
import br.com.recycletech.dao.FuncionarioDAO;
import br.com.recycletech.dao.ItemColetaDAO;
import br.com.recycletech.dao.MaterialDAO;
import br.com.recycletech.dao.RotaDAO;
import br.com.recycletech.model.Coleta;
import br.com.recycletech.model.ItemColeta;
import br.com.recycletech.model.Opcoes;
import br.com.recycletech.service.ColetaService;
import br.com.recycletech.util.ValidacaoException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Coletas realizadas + itens recolhidos (ItemColeta).
 * Form de nova coleta envia os itens como listas paralelas:
 *   itemMaterialId[], itemPesoKg[], itemQuantidade[], itemCondicao[], itemDestino[]
 * Selects: "agendamentos" (sem coleta), "rotas", "funcionarios", "materiais".
 * GET  ?acao=ver&id=N  -> admin/coletas/detalhe.jsp ("coleta" com itens, "materiais")
 * POST acao=addItem (id, materialId, pesoKg, quantidade, condicao, destino, valorEstimado, observacao)
 * POST acao=removerItem (id, itemId)
 * POST acao=certificado (id) -> emite certificado
 */
@WebServlet("/admin/coletas")
public class ColetaServlet extends CrudServlet<Coleta> {

    private final ColetaDAO dao = new ColetaDAO();
    private final ColetaService service = new ColetaService();

    @Override protected String pasta() { return "coletas"; }
    @Override protected String entidade() { return "Coleta"; }
    @Override protected List<Coleta> listar() { return dao.listar(); }
    @Override protected Coleta buscar(int id) { return dao.buscarPorId(id); }
    @Override protected Integer idDe(Coleta o) { return o.getId(); }
    @Override protected void atualizar(Coleta o) { dao.atualizar(o); }
    @Override protected void excluir(int id) { dao.excluir(id); }

    @Override
    protected Coleta novo() {
        Coleta c = new Coleta();
        c.setDataColeta(LocalDate.now());
        return c;
    }

    @Override
    protected void inserir(Coleta o) throws ValidacaoException {
        service.registrar(o, o.getItens());
    }

    @Override
    protected void carregarAuxiliares(HttpServletRequest req) {
        req.setAttribute("agendamentos", new AgendamentoDAO().listarSemColeta());
        req.setAttribute("rotas", new RotaDAO().listarAtivas());
        req.setAttribute("funcionarios", new FuncionarioDAO().listarAtivos());
        req.setAttribute("materiais", new MaterialDAO().listarAtivos());
    }

    @Override
    protected void preencher(Coleta o, Form f) {
        o.setId(f.inteiro("id", "id"));
        o.setAgendamentoId(f.inteiro("agendamentoId", "Agendamento"));
        o.setRotaId(f.inteiro("rotaId", "Rota"));
        o.setFuncionarioId(f.inteiroObrigatorio("funcionarioId", "Funcionário"));
        o.setDataColeta(f.dataObrigatoria("dataColeta", "Data da coleta"));
        o.setHoraInicio(f.hora("horaInicio", "Hora de início"));
        o.setHoraFim(f.hora("horaFim", "Hora de fim"));
        o.setObservacao(f.str("observacao"));
        if (o.getDataColeta() != null && o.getDataColeta().isAfter(LocalDate.now())) {
            f.erro("A data da coleta não pode ser futura.");
        }
        if (o.getHoraInicio() != null && o.getHoraFim() != null && !o.getHoraFim().isAfter(o.getHoraInicio())) {
            f.erro("A hora de fim deve ser depois do início.");
        }
        if (o.getId() == null) {
            lerItens(o, f);
        }
    }

    private void lerItens(Coleta o, Form f) {
        String[] mat = f.lista("itemMaterialId");
        String[] peso = f.lista("itemPesoKg");
        String[] qtd = f.lista("itemQuantidade");
        String[] cond = f.lista("itemCondicao");
        String[] dest = f.lista("itemDestino");
        for (int i = 0; i < mat.length; i++) {
            if (mat[i] == null || mat[i].isBlank()) {
                continue; // linha vazia
            }
            ItemColeta it = new ItemColeta();
            try {
                it.setMaterialId(Integer.valueOf(mat[i]));
            } catch (NumberFormatException e) {
                f.erro("Material inválido no item " + (i + 1) + ".");
                continue;
            }
            it.setPesoKg(f.decimalDe(i < peso.length ? peso[i] : null, "Peso do item " + (i + 1)));
            if (it.getPesoKg() == null || it.getPesoKg().compareTo(BigDecimal.ZERO) <= 0) {
                f.erro("Informe um peso maior que zero no item " + (i + 1) + ".");
            }
            try {
                it.setQuantidade(i < qtd.length && !qtd[i].isBlank() ? Integer.valueOf(qtd[i].trim()) : 1);
            } catch (NumberFormatException e) {
                f.erro("Quantidade inválida no item " + (i + 1) + ".");
            }
            it.setCondicao(i < cond.length && Opcoes.CONDICOES.containsKey(cond[i]) ? cond[i] : "sucata");
            it.setDestino(i < dest.length && Opcoes.DESTINOS.containsKey(dest[i]) ? dest[i] : "reciclagem");
            o.getItens().add(it);
        }
    }

    @Override
    protected boolean acaoGet(String acao, HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (!"ver".equals(acao)) {
            return false;
        }
        Integer id = idParam(req);
        Coleta c = id == null ? null : dao.buscarPorId(id);
        if (c == null) {
            erro(req, "Coleta não encontrada.");
            redirect(req, resp, urlLista());
            return true;
        }
        c.setItens(new ItemColetaDAO().listarPorColeta(id));
        req.setAttribute("coleta", c);
        req.setAttribute("materiais", new MaterialDAO().listarAtivos());
        render(req, resp, "admin/coletas/detalhe.jsp");
        return true;
    }

    @Override
    protected boolean acaoPost(String acao, HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Integer id = idParam(req);
        if (id == null) {
            return false;
        }
        Form f = new Form(req);
        switch (acao) {
            case "addItem" -> {
                ItemColeta it = new ItemColeta();
                it.setColetaId(id);
                it.setMaterialId(f.inteiroObrigatorio("materialId", "Material"));
                it.setPesoKg(f.decimalObrigatorio("pesoKg", "Peso (kg)"));
                Integer qtd = f.inteiro("quantidade", "Quantidade");
                it.setQuantidade(qtd == null ? 1 : qtd);
                it.setCondicao(f.opcao("condicao", "Condição", Opcoes.chaves(Opcoes.CONDICOES)));
                it.setDestino(f.opcao("destino", "Destino", Opcoes.chaves(Opcoes.DESTINOS)));
                it.setValorEstimado(f.decimal("valorEstimado", "Valor estimado"));
                it.setObservacao(f.str("observacao"));
                if (it.getPesoKg() != null && it.getPesoKg().compareTo(BigDecimal.ZERO) <= 0) {
                    f.erro("O peso deve ser maior que zero.");
                }
                try {
                    f.validar();
                    service.adicionarItem(it);
                    sucesso(req, "Item adicionado.");
                } catch (ValidacaoException e) {
                    erro(req, e.getMessage());
                }
            }
            case "removerItem" -> {
                Integer itemId = f.inteiro("itemId", "itemId");
                ItemColeta it = itemId == null ? null : new ItemColetaDAO().buscarPorId(itemId);
                if (it != null && it.getColetaId().equals(id)) {
                    service.removerItem(itemId);
                    sucesso(req, "Item removido.");
                }
            }
            case "certificado" -> {
                try {
                    service.emitirCertificado(id);
                    sucesso(req, "Certificado emitido.");
                } catch (ValidacaoException e) {
                    erro(req, e.getMessage());
                }
            }
            default -> {
                return false;
            }
        }
        redirect(req, resp, urlLista() + "?acao=ver&id=" + id);
        return true;
    }
}
