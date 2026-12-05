<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<c:set var="titulo" value="Usuários"/>
<c:set var="menu" value="usuarios"/>
<%@ include file="/WEB-INF/views/inc/topo.jspf" %>

<div class="d-flex justify-content-between align-items-center mb-3">
    <h2>Usuários - Lista geral</h2>
    <a href="${ctx}/admin/usuarios?acao=novo" class="btn btn-success"><span class="material-symbols-outlined">add</span> Novo usuário</a>
</div>

<div class="table-responsive"><table class="table tabela-crud bg-white shadow-sm align-middle">
    <thead><tr><th>#</th><th>Nome</th><th>E-mail (login)</th><th>Perfil</th><th>Último acesso</th><th>Tentativas</th><th>Ativo</th><th>Ações</th></tr></thead>
    <tbody>
    <c:forEach items="${lista}" var="o">
        <tr>
            <td><strong>${o.id}</strong></td>
            <td><c:out value="${o.nomeExibicao}"/></td>
            <td><c:out value="${o.login}"/></td>
            <td>${opcoes.perfis[o.perfil]}</td>
            <td class="text-nowrap"><rt:data valor="${o.ultimoAcesso}"/></td>
            <td>${o.tentativasLogin >= 5 ? '<span class="badge bg-danger">Bloqueado</span>' : o.tentativasLogin}</td>
            <td>${o.ativo ? 'Sim' : 'Não'}</td>
            <td class="text-nowrap">
                <a href="${ctx}/admin/usuarios?acao=editar&id=${o.id}" class="btn btn-warning btn-sm"><span class="material-symbols-outlined">edit</span> Editar</a>
                <form method="post" action="${ctx}/admin/usuarios" class="d-inline" onsubmit="return confirm('Excluir este usuário?')">
                    <input type="hidden" name="acao" value="excluir"><input type="hidden" name="id" value="${o.id}">
                    <button class="btn btn-danger btn-sm"><span class="material-symbols-outlined">delete</span> Excluir</button>
                </form>
            </td>
        </tr>
    </c:forEach>
    <c:if test="${empty lista}"><tr><td colspan="8" class="text-muted">Nenhum usuário cadastrado.</td></tr></c:if>
    </tbody>
</table></div>

<%@ include file="/WEB-INF/views/inc/rodape.jspf" %>
