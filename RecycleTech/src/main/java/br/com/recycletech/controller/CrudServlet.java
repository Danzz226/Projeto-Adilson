package br.com.recycletech.controller;

import br.com.recycletech.dao.DAOException;
import br.com.recycletech.util.ValidacaoException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Servlet genérico de cadastro (CRUD) para a área administrativa.
 *
 * GET  ?acao=listar (padrão) -> admin/{pasta}/lista.jsp   (atributo "lista")
 * GET  ?acao=novo            -> admin/{pasta}/form.jsp    (atributo "obj")
 * GET  ?acao=editar&id=N     -> admin/{pasta}/form.jsp    (atributo "obj")
 * POST acao=salvar           -> insere/atualiza e volta para a lista
 * POST acao=excluir&id=N     -> exclui e volta para a lista
 * Outras ações são tratadas em acaoGet/acaoPost pelas subclasses.
 */
public abstract class CrudServlet<T> extends BaseServlet {

    /** Nome da pasta das views e do caminho da URL (ex.: "bairros"). */
    protected abstract String pasta();

    /** Nome legível para mensagens (ex.: "Bairro"). */
    protected abstract String entidade();

    protected abstract List<T> listar();

    protected abstract T buscar(int id);

    protected abstract T novo();

    protected abstract Integer idDe(T obj);

    /**
     * Copia os campos do formulário para obj (inclusive o id, quando edição).
     * Erros de conversão/obrigatoriedade são acumulados em f.
     */
    protected abstract void preencher(T obj, Form f);

    protected abstract void inserir(T obj) throws ValidacaoException;

    protected abstract void atualizar(T obj) throws ValidacaoException;

    protected abstract void excluir(int id);

    /** Listas auxiliares para os selects do formulário. */
    protected void carregarAuxiliares(HttpServletRequest req) {
    }

    protected boolean acaoGet(String acao, HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        return false;
    }

    protected boolean acaoPost(String acao, HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        return false;
    }

    protected String urlLista() {
        return "/admin/" + pasta();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String acao = acao(req, "listar");
        switch (acao) {
            case "listar" -> {
                req.setAttribute("lista", listar());
                render(req, resp, "admin/" + pasta() + "/lista.jsp");
            }
            case "novo" ->
                mostrarFormulario(req, resp, novo());
            case "editar" -> {
                Integer id = idParam(req);
                T obj = id == null ? null : buscar(id);
                if (obj == null) {
                    erro(req, entidade() + " não encontrado(a).");
                    redirect(req, resp, urlLista());
                } else {
                    mostrarFormulario(req, resp, obj);
                }
            }
            default -> {
                if (!acaoGet(acao, req, resp)) {
                    resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                }
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String acao = acao(req, "salvar");
        switch (acao) {
            case "salvar" ->
                salvar(req, resp);
            case "excluir" -> {
                Integer id = idParam(req);
                try {
                    if (id != null) {
                        excluir(id);
                        sucesso(req, entidade() + " excluído(a) com sucesso.");
                    }
                } catch (DAOException e) {
                    erro(req, e.isViolacaoIntegridade()
                            ? "Não é possível excluir: existem registros vinculados. Considere desativar."
                            : "Erro ao excluir: " + e.getMessage());
                }
                redirect(req, resp, urlLista());
            }
            default -> {
                if (!acaoPost(acao, req, resp)) {
                    resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                }
            }
        }
    }

    private void salvar(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        T obj = novo();
        Form f = new Form(req);
        try {
            preencher(obj, f);
            f.validar();
            if (idDe(obj) == null) {
                inserir(obj);
            } else {
                atualizar(obj);
            }
            sucesso(req, entidade() + " salvo(a) com sucesso.");
            redirect(req, resp, urlLista());
        } catch (ValidacaoException e) {
            req.setAttribute("erro", e.getMessage());
            mostrarFormulario(req, resp, obj);
        } catch (DAOException e) {
            req.setAttribute("erro", e.isViolacaoIntegridade()
                    ? "Registro duplicado ou com vínculo inválido (verifique campos únicos)."
                    : "Erro ao salvar: " + e.getMessage());
            mostrarFormulario(req, resp, obj);
        }
    }

    protected void mostrarFormulario(HttpServletRequest req, HttpServletResponse resp, T obj)
            throws ServletException, IOException {
        req.setAttribute("obj", obj);
        carregarAuxiliares(req);
        render(req, resp, "admin/" + pasta() + "/form.jsp");
    }
}
