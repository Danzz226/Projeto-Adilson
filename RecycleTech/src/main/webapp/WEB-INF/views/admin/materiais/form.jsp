<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<c:set var="titulo" value="Material"/>
<c:set var="menu" value="materiais"/>
<%@ include file="/WEB-INF/views/inc/topo.jspf" %>

<h2 class="mb-3">${empty obj.id ? 'Novo material' : 'Editar material'}</h2>

<form method="post" action="${ctx}/admin/materiais" class="card card-body shadow-sm">
    <input type="hidden" name="acao" value="salvar">
    <input type="hidden" name="id" value="${obj.id}">
    <div class="row g-3">
        <div class="col-md-2"><label class="form-label">Código:</label>
            <input class="form-control" name="codigo" value="${fn:escapeXml(obj.codigo)}" required></div>
        <div class="col-md-4"><label class="form-label">Nome:</label>
            <input class="form-control" name="nome" value="${fn:escapeXml(obj.nome)}" required></div>
        <div class="col-md-3"><label class="form-label">Categoria:</label>
            <select class="form-select" name="categoria" required>
                <c:forEach items="${opcoes.categorias}" var="op"><option value="${op.key}" ${obj.categoria == op.key ? 'selected' : ''}>${op.value}</option></c:forEach>
            </select></div>
        <div class="col-md-3"><label class="form-label">Unidade de medida:</label>
            <select class="form-select" name="unidadeMedida" required>
                <c:forEach items="${opcoes.unidades}" var="op"><option value="${op.key}" ${obj.unidadeMedida == op.key ? 'selected' : ''}>${op.value}</option></c:forEach>
            </select></div>
        <div class="col-md-9"><label class="form-label">Descrição:</label>
            <input class="form-control" name="descricao" value="${fn:escapeXml(obj.descricao)}"></div>
        <div class="col-md-3"><label class="form-label">Valor de referência (R$/kg):</label>
            <input class="form-control" name="valorReferenciaKg" value="${obj.valorReferenciaKg}"></div>
        <div class="col-12"><label class="form-label">Instruções de descarte:</label>
            <textarea class="form-control" name="instrucoesDescarte" rows="2"><c:out value="${obj.instrucoesDescarte}"/></textarea></div>
        <div class="col-12">
            <div class="form-check form-check-inline">
                <input type="checkbox" class="form-check-input" id="perigoso" name="perigoso" ${obj.perigoso ? 'checked' : ''}>
                <label class="form-check-label" for="perigoso">Material perigoso</label></div>
            <div class="form-check form-check-inline">
                <input type="checkbox" class="form-check-input" id="ativo" name="ativo" ${obj.ativo ? 'checked' : ''}>
                <label class="form-check-label" for="ativo">Ativo</label></div>
        </div>
    </div>
    <div class="d-flex justify-content-end gap-2 mt-3">
        <a href="${ctx}/admin/materiais" class="btn btn-light border">Voltar</a>
        <button type="submit" class="btn btn-primary"><span class="material-symbols-outlined">save</span> Salvar</button>
    </div>
</form>

<%@ include file="/WEB-INF/views/inc/rodape.jspf" %>
