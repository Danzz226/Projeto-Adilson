<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<c:set var="titulo" value="Rota"/>
<c:set var="menu" value="rotas"/>
<%@ include file="/WEB-INF/views/inc/topo.jspf" %>

<h2 class="mb-3">${empty obj.id ? 'Nova rota' : 'Editar rota'}</h2>

<form method="post" action="${ctx}/admin/rotas" class="card card-body shadow-sm">
    <input type="hidden" name="acao" value="salvar">
    <input type="hidden" name="id" value="${obj.id}">
    <div class="row g-3">
        <div class="col-md-6"><label class="form-label">Nome:</label>
            <input class="form-control" name="nome" value="${fn:escapeXml(obj.nome)}" required></div>
        <div class="col-md-3"><label class="form-label">Dia da semana:</label>
            <select class="form-select" name="diaSemana" required>
                <c:forEach items="${opcoes.diasSemana}" var="op"><option value="${op.key}" ${obj.diaSemana == op.key ? 'selected' : ''}>${op.value}</option></c:forEach>
            </select></div>
        <div class="col-md-3"><label class="form-label">Turno:</label>
            <select class="form-select" name="turno" required>
                <c:forEach items="${opcoes.turnos}" var="op"><option value="${op.key}" ${obj.turno == op.key ? 'selected' : ''}>${op.value}</option></c:forEach>
            </select></div>
        <div class="col-md-6"><label class="form-label">Veículo:</label>
            <select class="form-select" name="veiculoId" required>
                <option value="">Selecione um veículo...</option>
                <c:forEach items="${veiculos}" var="v"><option value="${v.id}" ${obj.veiculoId == v.id ? 'selected' : ''}><c:out value="${v.placa} - ${v.modelo}"/></option></c:forEach>
            </select></div>
        <div class="col-md-6"><label class="form-label">Motorista:</label>
            <select class="form-select" name="motoristaId" required>
                <option value="">Selecione um motorista...</option>
                <c:forEach items="${motoristas}" var="m"><option value="${m.id}" ${obj.motoristaId == m.id ? 'selected' : ''}><c:out value="${m.nome}"/></option></c:forEach>
            </select></div>
        <div class="col-md-3"><label class="form-label">Início:</label>
            <input type="time" class="form-control" name="horarioInicio" value="<rt:data valor="${obj.horarioInicio}"/>"></div>
        <div class="col-md-3"><label class="form-label">Fim:</label>
            <input type="time" class="form-control" name="horarioFim" value="<rt:data valor="${obj.horarioFim}"/>"></div>
        <div class="col-md-3"><label class="form-label">Distância (km):</label>
            <input class="form-control" name="distanciaKm" value="${obj.distanciaKm}"></div>
        <div class="col-12"><label class="form-label">Observação:</label>
            <input class="form-control" name="observacao" value="${fn:escapeXml(obj.observacao)}"></div>
        <div class="col-12 form-check ms-2">
            <input type="checkbox" class="form-check-input" id="ativo" name="ativo" ${obj.ativo ? 'checked' : ''}>
            <label class="form-check-label" for="ativo">Ativa</label></div>
    </div>
    <div class="d-flex justify-content-end gap-2 mt-3">
        <a href="${ctx}/admin/rotas" class="btn btn-light border">Voltar</a>
        <button type="submit" class="btn btn-primary"><span class="material-symbols-outlined">save</span> Salvar</button>
    </div>
</form>

<%@ include file="/WEB-INF/views/inc/rodape.jspf" %>
