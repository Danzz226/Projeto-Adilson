<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<c:set var="titulo" value="Ponto de coleta"/>
<c:set var="menu" value="pontos"/>
<%@ include file="/WEB-INF/views/inc/topo.jspf" %>

<h2 class="mb-3">${empty obj.id ? 'Novo ponto de coleta' : 'Editar ponto de coleta'}</h2>

<form method="post" action="${ctx}/admin/pontos" class="card card-body shadow-sm">
    <input type="hidden" name="acao" value="salvar">
    <input type="hidden" name="id" value="${obj.id}">
    <div class="row g-3">
        <div class="col-md-6"><label class="form-label">Nome:</label>
            <input class="form-control" name="nome" value="${fn:escapeXml(obj.nome)}" required></div>
        <div class="col-md-6"><label class="form-label">Bairro:</label>
            <select class="form-select" name="bairroId" required>
                <option value="">Selecione...</option>
                <c:forEach items="${bairros}" var="b"><option value="${b.id}" ${obj.bairroId == b.id ? 'selected' : ''}><c:out value="${b.nome}"/></option></c:forEach>
            </select></div>
        <div class="col-md-6"><label class="form-label">Endereço:</label>
            <input class="form-control" name="logradouro" value="${fn:escapeXml(obj.logradouro)}" required></div>
        <div class="col-md-2"><label class="form-label">Número:</label>
            <input class="form-control" name="numero" value="${fn:escapeXml(obj.numero)}"></div>
        <div class="col-md-4"><label class="form-label">CEP:</label>
            <input class="form-control" name="cep" value="${fn:escapeXml(obj.cep)}"></div>
        <div class="col-md-4"><label class="form-label">Telefone:</label>
            <input class="form-control" name="telefone" value="${fn:escapeXml(obj.telefone)}"></div>
        <div class="col-md-2"><label class="form-label">Abertura:</label>
            <input type="time" class="form-control" name="horarioAbertura" value="<rt:data valor="${obj.horarioAbertura}"/>" required></div>
        <div class="col-md-2"><label class="form-label">Fechamento:</label>
            <input type="time" class="form-control" name="horarioFechamento" value="<rt:data valor="${obj.horarioFechamento}"/>" required></div>
        <div class="col-md-4"><label class="form-label">Dias de funcionamento:</label>
            <input class="form-control" name="diasFuncionamento" value="${fn:escapeXml(obj.diasFuncionamento)}" placeholder="Seg a Sáb" required></div>
        <div class="col-md-3"><label class="form-label">Latitude:</label>
            <input class="form-control" name="latitude" value="${obj.latitude}"></div>
        <div class="col-md-3"><label class="form-label">Longitude:</label>
            <input class="form-control" name="longitude" value="${obj.longitude}"></div>
        <div class="col-12 form-check ms-2">
            <input type="checkbox" class="form-check-input" id="ativo" name="ativo" ${obj.ativo ? 'checked' : ''}>
            <label class="form-check-label" for="ativo">Ativo</label></div>
    </div>
    <div class="d-flex justify-content-end gap-2 mt-3">
        <a href="${ctx}/admin/pontos" class="btn btn-light border">Voltar</a>
        <button type="submit" class="btn btn-primary"><span class="material-symbols-outlined">save</span> Salvar</button>
    </div>
</form>

<%@ include file="/WEB-INF/views/inc/rodape.jspf" %>
