<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<c:set var="titulo" value="Solicitante"/>
<c:set var="menu" value="solicitantes"/>
<%@ include file="/WEB-INF/views/inc/topo.jspf" %>

<h2 class="mb-3">${empty obj.id ? 'Novo solicitante' : 'Editar solicitante'}</h2>

<form method="post" action="${ctx}/admin/solicitantes" class="card card-body shadow-sm">
    <input type="hidden" name="acao" value="salvar">
    <input type="hidden" name="id" value="${obj.id}">
    <div class="row g-3">
        <div class="col-md-3"><label class="form-label">Tipo:</label>
            <select class="form-select" name="tipo" required>
                <c:forEach items="${opcoes.tiposSolicitante}" var="op"><option value="${op.key}" ${obj.tipo == op.key ? 'selected' : ''}>${op.value}</option></c:forEach>
            </select></div>
        <div class="col-md-6"><label class="form-label">Nome / Razão social:</label>
            <input class="form-control" name="nome" value="${fn:escapeXml(obj.nome)}" required></div>
        <div class="col-md-3"><label class="form-label">CPF/CNPJ:</label>
            <input class="form-control" name="cpfCnpj" value="${fn:escapeXml(obj.cpfCnpj)}" required></div>
        <div class="col-md-4"><label class="form-label">Telefone:</label>
            <input class="form-control" name="telefone" value="${fn:escapeXml(obj.telefone)}"></div>
        <div class="col-md-8"><label class="form-label">E-mail:</label>
            <input type="email" class="form-control" name="email" value="${fn:escapeXml(obj.email)}"></div>
        <div class="col-md-3"><label class="form-label">CEP:</label>
            <input class="form-control" name="cep" value="${fn:escapeXml(obj.cep)}"></div>
        <div class="col-md-5"><label class="form-label">Rua:</label>
            <input class="form-control" name="logradouro" value="${fn:escapeXml(obj.logradouro)}"></div>
        <div class="col-md-2"><label class="form-label">Número:</label>
            <input class="form-control" name="numero" value="${fn:escapeXml(obj.numero)}"></div>
        <div class="col-md-2"><label class="form-label">Complemento:</label>
            <input class="form-control" name="complemento" value="${fn:escapeXml(obj.complemento)}"></div>
        <div class="col-md-6"><label class="form-label">Cidade:</label>
            <input class="form-control" name="cidade" value="${fn:escapeXml(obj.cidade)}"></div>
        <div class="col-md-6"><label class="form-label">Bairro:</label>
            <select class="form-select" name="bairroId">
                <option value="">Selecione...</option>
                <c:forEach items="${bairros}" var="b"><option value="${b.id}" ${obj.bairroId == b.id ? 'selected' : ''}><c:out value="${b.nome}"/></option></c:forEach>
            </select></div>
        <div class="col-12 form-check ms-2">
            <input type="checkbox" class="form-check-input" id="ativo" name="ativo" ${obj.ativo ? 'checked' : ''}>
            <label class="form-check-label" for="ativo">Ativo</label></div>
    </div>
    <div class="d-flex justify-content-end gap-2 mt-3">
        <a href="${ctx}/admin/solicitantes" class="btn btn-light border">Voltar</a>
        <button type="submit" class="btn btn-primary"><span class="material-symbols-outlined">save</span> Salvar</button>
    </div>
</form>

<%@ include file="/WEB-INF/views/inc/rodape.jspf" %>
