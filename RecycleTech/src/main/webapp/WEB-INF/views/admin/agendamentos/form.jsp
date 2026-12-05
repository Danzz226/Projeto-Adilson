<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<c:set var="titulo" value="Agendamento"/>
<c:set var="menu" value="agendamentos"/>
<%@ include file="/WEB-INF/views/inc/topo.jspf" %>

<h2 class="mb-3">${empty obj.id ? 'Novo agendamento' : 'Editar agendamento ' += obj.codigoRastreio}</h2>

<form method="post" action="${ctx}/admin/agendamentos" class="card card-body shadow-sm">
    <input type="hidden" name="acao" value="salvar">
    <input type="hidden" name="id" value="${obj.id}">
    <input type="hidden" name="codigoRastreio" value="${obj.codigoRastreio}">

    <fieldset class="bloco">
        <legend>Informações principais</legend>
        <div class="row g-3">
            <div class="col-md-6"><label class="form-label">Solicitante:</label>
                <select class="form-select" name="solicitanteId" required>
                    <option value="">Selecione um solicitante...</option>
                    <c:forEach items="${solicitantes}" var="s"><option value="${s.id}" ${obj.solicitanteId == s.id ? 'selected' : ''}><c:out value="${s.nome} (${s.cpfCnpj})"/></option></c:forEach>
                </select></div>
            <div class="col-md-3"><label class="form-label">Data agendada:</label>
                <input type="date" class="form-control" name="dataAgendada" value="${obj.dataAgendada}" required></div>
            <div class="col-md-3"><label class="form-label">Turno:</label>
                <select class="form-select" name="turnoPreferido" required>
                    <c:forEach items="${opcoes.turnos}" var="op"><option value="${op.key}" ${obj.turnoPreferido == op.key ? 'selected' : ''}>${op.value}</option></c:forEach>
                </select></div>
            <div class="col-md-6"><label class="form-label">Rota (obrigatória para "Agendado"):</label>
                <select class="form-select" name="rotaId">
                    <option value="">Sem rota definida</option>
                    <c:forEach items="${rotas}" var="r"><option value="${r.id}" ${obj.rotaId == r.id ? 'selected' : ''}><c:out value="${r.nome}"/></option></c:forEach>
                </select></div>
            <div class="col-md-3"><label class="form-label">Status:</label>
                <select class="form-select" name="status" required>
                    <c:forEach items="${opcoes.statusAgendamento}" var="op"><option value="${op.key}" ${obj.status == op.key ? 'selected' : ''}>${op.value}</option></c:forEach>
                </select></div>
            <div class="col-md-3"><label class="form-label">Peso estimado (kg):</label>
                <input class="form-control" name="pesoEstimadoKg" value="${obj.pesoEstimadoKg}"></div>
        </div>
    </fieldset>

    <fieldset class="bloco">
        <legend>Endereço da coleta</legend>
        <div class="row g-3">
            <div class="col-md-3"><label class="form-label">CEP:</label>
                <input class="form-control" name="cep" value="${fn:escapeXml(obj.cep)}"></div>
            <div class="col-md-5"><label class="form-label">Endereço:</label>
                <input class="form-control" name="logradouro" value="${fn:escapeXml(obj.logradouro)}" required></div>
            <div class="col-md-1"><label class="form-label">Nº:</label>
                <input class="form-control" name="numero" value="${fn:escapeXml(obj.numero)}"></div>
            <div class="col-md-3"><label class="form-label">Bairro:</label>
                <select class="form-select" name="bairroId">
                    <option value="">Selecione...</option>
                    <c:forEach items="${bairros}" var="b"><option value="${b.id}" ${obj.bairroId == b.id ? 'selected' : ''}><c:out value="${b.nome}"/></option></c:forEach>
                </select></div>
        </div>
    </fieldset>

    <fieldset class="bloco">
        <legend>Itens</legend>
        <div class="row g-3">
            <div class="col-12"><label class="form-label">Descrição dos itens:</label>
                <textarea class="form-control" name="descricaoItens" rows="2" required><c:out value="${obj.descricaoItens}"/></textarea></div>
            <div class="col-12"><label class="form-label">Observação:</label>
                <input class="form-control" name="observacao" value="${fn:escapeXml(obj.observacao)}"></div>
        </div>
    </fieldset>

    <div class="d-flex justify-content-end gap-2">
        <a href="${ctx}/admin/agendamentos" class="btn btn-light border">Voltar</a>
        <button type="submit" class="btn btn-primary"><span class="material-symbols-outlined">save</span> Salvar</button>
    </div>
</form>

<%@ include file="/WEB-INF/views/inc/rodape.jspf" %>
