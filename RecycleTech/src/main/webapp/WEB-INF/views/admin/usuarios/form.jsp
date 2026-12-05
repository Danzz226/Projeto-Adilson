<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<c:set var="titulo" value="Usuário"/>
<c:set var="menu" value="usuarios"/>
<%@ include file="/WEB-INF/views/inc/topo.jspf" %>

<h2 class="mb-3">${empty obj.id ? 'Novo usuário' : 'Editar usuário'}</h2>

<form method="post" action="${ctx}/admin/usuarios" class="card card-body shadow-sm">
    <input type="hidden" name="acao" value="salvar">
    <input type="hidden" name="id" value="${obj.id}">
    <div class="row g-3">
        <div class="col-md-6"><label class="form-label">Nome:</label>
            <input class="form-control" name="nomeExibicao" value="${fn:escapeXml(obj.nomeExibicao)}" required></div>
        <div class="col-md-6"><label class="form-label">E-mail (login):</label>
            <input type="email" class="form-control" name="login" value="${fn:escapeXml(obj.login)}" required></div>
        <div class="col-md-4"><label class="form-label">Perfil:</label>
            <select class="form-select" name="perfil" required>
                <c:forEach items="${opcoes.perfis}" var="op"><option value="${op.key}" ${obj.perfil == op.key ? 'selected' : ''}>${op.value}</option></c:forEach>
            </select></div>
        <div class="col-md-8"><label class="form-label">Senha ${empty obj.id ? '(mínimo 8 caracteres)' : '(deixe em branco para manter a atual)'}:</label>
            <input type="password" class="form-control" name="senha" minlength="8" ${empty obj.id ? 'required' : ''}></div>
        <div class="col-12 form-check ms-2">
            <input type="checkbox" class="form-check-input" id="ativo" name="ativo" ${obj.ativo ? 'checked' : ''}>
            <label class="form-check-label" for="ativo">Ativo (salvar também desbloqueia o login)</label></div>
    </div>
    <div class="d-flex justify-content-end gap-2 mt-3">
        <a href="${ctx}/admin/usuarios" class="btn btn-light border">Voltar</a>
        <button type="submit" class="btn btn-primary"><span class="material-symbols-outlined">save</span> Salvar</button>
    </div>
</form>

<%@ include file="/WEB-INF/views/inc/rodape.jspf" %>
