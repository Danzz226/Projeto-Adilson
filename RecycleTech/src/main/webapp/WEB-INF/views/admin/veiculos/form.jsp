<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<c:set var="titulo" value="Veículo"/>
<c:set var="menu" value="veiculos"/>
<%@ include file="/WEB-INF/views/inc/topo.jspf" %>

<h2 class="mb-3">${empty obj.id ? 'Novo veículo' : 'Editar veículo'}</h2>

<form method="post" action="${ctx}/admin/veiculos" class="card card-body shadow-sm">
    <input type="hidden" name="acao" value="salvar">
    <input type="hidden" name="id" value="${obj.id}">
    <div class="row g-3">
        <div class="col-md-3"><label class="form-label">Placa:</label>
            <input class="form-control" name="placa" value="${fn:escapeXml(obj.placa)}" placeholder="ABC1D23" required></div>
        <div class="col-md-3"><label class="form-label">Marca:</label>
            <input class="form-control" name="marca" value="${fn:escapeXml(obj.marca)}" required></div>
        <div class="col-md-4"><label class="form-label">Modelo:</label>
            <input class="form-control" name="modelo" value="${fn:escapeXml(obj.modelo)}" required></div>
        <div class="col-md-2"><label class="form-label">Ano:</label>
            <input type="number" class="form-control" name="ano" value="${obj.ano}"></div>
        <div class="col-md-3"><label class="form-label">Tipo:</label>
            <select class="form-select" name="tipo" required>
                <c:forEach items="${opcoes.tiposVeiculo}" var="op"><option value="${op.key}" ${obj.tipo == op.key ? 'selected' : ''}>${op.value}</option></c:forEach>
            </select></div>
        <div class="col-md-3"><label class="form-label">Capacidade (kg):</label>
            <input class="form-control" name="capacidadeKg" value="${obj.capacidadeKg}" required></div>
        <div class="col-md-3"><label class="form-label">RENAVAM:</label>
            <input class="form-control" name="renavam" value="${fn:escapeXml(obj.renavam)}"></div>
        <div class="col-md-3"><label class="form-label">Km atual:</label>
            <input type="number" class="form-control" name="kmAtual" value="${obj.kmAtual}"></div>
        <div class="col-md-3"><label class="form-label">Última manutenção:</label>
            <input type="date" class="form-control" name="dataUltimaManutencao" value="${obj.dataUltimaManutencao}"></div>
        <div class="col-12 form-check ms-2">
            <input type="checkbox" class="form-check-input" id="ativo" name="ativo" ${obj.ativo ? 'checked' : ''}>
            <label class="form-check-label" for="ativo">Ativo</label></div>
    </div>
    <div class="d-flex justify-content-end gap-2 mt-3">
        <a href="${ctx}/admin/veiculos" class="btn btn-light border">Voltar</a>
        <button type="submit" class="btn btn-primary"><span class="material-symbols-outlined">save</span> Salvar</button>
    </div>
</form>

<%@ include file="/WEB-INF/views/inc/rodape.jspf" %>
