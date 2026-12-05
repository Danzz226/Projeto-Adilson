<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<c:set var="titulo" value="Funcionário"/>
<c:set var="menu" value="funcionarios"/>
<%@ include file="/WEB-INF/views/inc/topo.jspf" %>

<h2 class="mb-3">${empty obj.id ? 'Novo funcionário' : 'Editar funcionário'}</h2>

<form method="post" action="${ctx}/admin/funcionarios" class="card card-body shadow-sm">
    <input type="hidden" name="acao" value="salvar">
    <input type="hidden" name="id" value="${obj.id}">
    <div class="row g-3">
        <div class="col-md-6"><label class="form-label">Nome:</label>
            <input class="form-control" name="nome" value="${fn:escapeXml(obj.nome)}" required></div>
        <div class="col-md-3"><label class="form-label">CPF:</label>
            <input class="form-control" name="cpf" value="${fn:escapeXml(obj.cpf)}" placeholder="000.000.000-00" required></div>
        <div class="col-md-3"><label class="form-label">Cargo:</label>
            <select class="form-select" name="cargo" required>
                <c:forEach items="${opcoes.cargos}" var="op"><option value="${op.key}" ${obj.cargo == op.key ? 'selected' : ''}>${op.value}</option></c:forEach>
            </select></div>
        <div class="col-md-4"><label class="form-label">Telefone:</label>
            <input class="form-control" name="telefone" value="${fn:escapeXml(obj.telefone)}"></div>
        <div class="col-md-5"><label class="form-label">E-mail:</label>
            <input type="email" class="form-control" name="email" value="${fn:escapeXml(obj.email)}"></div>
        <div class="col-md-3"><label class="form-label">CNH (obrigatória para motorista):</label>
            <input class="form-control" name="cnh" value="${fn:escapeXml(obj.cnh)}"></div>
        <div class="col-md-3"><label class="form-label">Data de admissão:</label>
            <input type="date" class="form-control" name="dataAdmissao" value="${obj.dataAdmissao}" required></div>
        <div class="col-md-3"><label class="form-label">Salário (R$):</label>
            <input class="form-control" name="salario" value="${obj.salario}"></div>
        <div class="col-md-6"><label class="form-label">Usuário de acesso (opcional):</label>
            <select class="form-select" name="usuarioId">
                <option value="">Sem acesso ao sistema</option>
                <c:forEach items="${usuarios}" var="us">
                    <option value="${us.id}" ${obj.usuarioId == us.id ? 'selected' : ''}><c:out value="${us.nomeExibicao} (${us.login})"/></option>
                </c:forEach>
            </select></div>
        <div class="col-12 form-check ms-2">
            <input type="checkbox" class="form-check-input" id="ativo" name="ativo" ${obj.ativo ? 'checked' : ''}>
            <label class="form-check-label" for="ativo">Ativo</label></div>
    </div>
    <div class="d-flex justify-content-end gap-2 mt-3">
        <a href="${ctx}/admin/funcionarios" class="btn btn-light border">Voltar</a>
        <button type="submit" class="btn btn-primary"><span class="material-symbols-outlined">save</span> Salvar</button>
    </div>
</form>

<%@ include file="/WEB-INF/views/inc/rodape.jspf" %>
