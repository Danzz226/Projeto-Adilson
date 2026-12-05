<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<c:set var="titulo" value="Bairro"/>
<c:set var="menu" value="bairros"/>
<%@ include file="/WEB-INF/views/inc/topo.jspf" %>

<h2 class="mb-3">${empty obj.id ? 'Novo bairro' : 'Editar bairro'}</h2>

<form method="post" action="${ctx}/admin/bairros" class="card card-body shadow-sm">
    <input type="hidden" name="acao" value="salvar">
    <input type="hidden" name="id" value="${obj.id}">
    <div class="row g-3">
        <div class="col-md-6"><label class="form-label">Nome:</label>
            <input class="form-control" name="nome" value="${fn:escapeXml(obj.nome)}" required></div>
        <div class="col-md-3"><label class="form-label">Região:</label>
            <select class="form-select" name="regiao" required>
                <c:forEach items="${opcoes.regioes}" var="op"><option value="${op.key}" ${obj.regiao == op.key ? 'selected' : ''}>${op.value}</option></c:forEach>
            </select></div>
        <div class="col-md-3"><label class="form-label">População estimada:</label>
            <input type="number" class="form-control" name="populacaoEstimada" value="${obj.populacaoEstimada}"></div>
        <div class="col-md-5"><label class="form-label">Cidade:</label>
            <input class="form-control" name="cidade" value="${fn:escapeXml(empty obj.cidade ? 'Mogi das Cruzes' : obj.cidade)}" required></div>
        <div class="col-md-1"><label class="form-label">UF:</label>
            <input class="form-control" name="uf" maxlength="2" value="${empty obj.uf ? 'SP' : obj.uf}" required></div>
        <div class="col-md-3"><label class="form-label">CEP inicial:</label>
            <input class="form-control" name="cepInicial" value="${fn:escapeXml(obj.cepInicial)}" placeholder="00000-000"></div>
        <div class="col-md-3"><label class="form-label">CEP final:</label>
            <input class="form-control" name="cepFinal" value="${fn:escapeXml(obj.cepFinal)}" placeholder="00000-000"></div>
        <div class="col-12"><label class="form-label">Observação:</label>
            <input class="form-control" name="observacao" value="${fn:escapeXml(obj.observacao)}"></div>
        <div class="col-12 form-check ms-2">
            <input type="checkbox" class="form-check-input" id="ativo" name="ativo" ${obj.ativo ? 'checked' : ''}>
            <label class="form-check-label" for="ativo">Ativo</label></div>
    </div>
    <div class="d-flex justify-content-end gap-2 mt-3">
        <a href="${ctx}/admin/bairros" class="btn btn-light border">Voltar</a>
        <button type="submit" class="btn btn-primary"><span class="material-symbols-outlined">save</span> Salvar</button>
    </div>
</form>

<%@ include file="/WEB-INF/views/inc/rodape.jspf" %>
