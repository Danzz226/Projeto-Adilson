<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<c:set var="titulo" value="Materiais do ponto"/>
<c:set var="menu" value="pontos"/>
<%@ include file="/WEB-INF/views/inc/topo.jspf" %>

<h2>Materiais aceitos - <c:out value="${ponto.nome}"/></h2>
<p class="text-muted"><c:out value="${ponto.logradouro}, ${ponto.numero} - ${ponto.bairroNome}"/></p>

<form method="post" action="${ctx}/admin/pontos" class="card card-body shadow-sm mb-4">
    <input type="hidden" name="acao" value="addMaterial">
    <input type="hidden" name="id" value="${ponto.id}">
    <fieldset class="bloco mb-0">
        <legend>Adicionar material ao ponto</legend>
        <div class="row g-3 align-items-end">
            <div class="col-md-4"><label class="form-label">Material:</label>
                <select class="form-select" name="materialId" required>
                    <option value="">Selecione um material...</option>
                    <c:forEach items="${materiais}" var="m"><option value="${m.id}"><c:out value="${m.nome}"/></option></c:forEach>
                </select></div>
            <div class="col-md-2"><label class="form-label">Capacidade máx.:</label>
                <input class="form-control" name="capacidadeMaxima"></div>
            <div class="col-md-2"><label class="form-label">Qtd. atual:</label>
                <input class="form-control" name="quantidadeAtual" value="0"></div>
            <div class="col-md-2"><label class="form-label">Aceita desde:</label>
                <input type="date" class="form-control" name="aceitaDesde"></div>
            <div class="col-md-2"><button class="btn btn-success w-100"><span class="material-symbols-outlined">add</span> Adicionar</button></div>
            <div class="col-12"><input class="form-control" name="observacao" placeholder="Observação (opcional)"></div>
        </div>
    </fieldset>
</form>

<div class="table-responsive"><table class="table tabela-crud bg-white shadow-sm align-middle">
    <thead><tr><th>Material</th><th>Unidade</th><th>Capacidade máx.</th><th>Qtd. atual</th><th>Aceita desde</th><th>Observação</th><th>Ação</th></tr></thead>
    <tbody>
    <c:forEach items="${aceitos}" var="pm">
        <tr>
            <td><c:out value="${pm.materialNome}"/></td>
            <td>${pm.unidadeMedida}</td>
            <td><fmt:formatNumber value="${pm.capacidadeMaxima}"/></td>
            <td><fmt:formatNumber value="${pm.quantidadeAtual}"/></td>
            <td class="text-nowrap"><rt:data valor="${pm.aceitaDesde}"/></td>
            <td><c:out value="${pm.observacao}"/></td>
            <td>
                <form method="post" action="${ctx}/admin/pontos" onsubmit="return confirm('Remover este material do ponto?')">
                    <input type="hidden" name="acao" value="removerMaterial"><input type="hidden" name="id" value="${ponto.id}">
                    <input type="hidden" name="pmId" value="${pm.id}">
                    <button class="btn btn-danger btn-sm"><span class="material-symbols-outlined">delete</span> Remover</button>
                </form>
            </td>
        </tr>
    </c:forEach>
    <c:if test="${empty aceitos}"><tr><td colspan="7" class="text-muted">Nenhum material cadastrado neste ponto.</td></tr></c:if>
    </tbody>
</table></div>
<a href="${ctx}/admin/pontos" class="btn btn-light border">Voltar</a>

<%@ include file="/WEB-INF/views/inc/rodape.jspf" %>
