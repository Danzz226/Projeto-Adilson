<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<c:set var="titulo" value="Solicitantes"/>
<c:set var="menu" value="solicitantes"/>
<%@ include file="/WEB-INF/views/inc/topo.jspf" %>

<div class="d-flex justify-content-between align-items-center mb-3">
    <h2>Solicitantes - Lista geral</h2>
    <a href="${ctx}/admin/solicitantes?acao=novo" class="btn btn-success"><span class="material-symbols-outlined">add</span> Novo solicitante</a>
</div>

<div class="table-responsive"><table class="table tabela-crud bg-white shadow-sm align-middle">
    <thead><tr><th>#</th><th>Tipo</th><th>Nome / Razão social</th><th>CPF/CNPJ</th><th>Telefone</th><th>E-mail</th><th>Bairro</th><th>Ativo</th><th>Ações</th></tr></thead>
    <tbody>
    <c:forEach items="${lista}" var="o">
        <tr>
            <td><strong>${o.id}</strong></td>
            <td>${o.tipo}</td>
            <td><c:out value="${o.nome}"/></td>
            <td>${o.cpfCnpj}</td>
            <td><c:out value="${o.telefone}"/></td>
            <td><c:out value="${o.email}"/></td>
            <td><c:out value="${o.bairroNome}"/></td>
            <td>${o.ativo ? 'Sim' : 'Não'}</td>
            <td class="text-nowrap">
                <a href="${ctx}/admin/solicitantes?acao=editar&id=${o.id}" class="btn btn-warning btn-sm"><span class="material-symbols-outlined">edit</span> Editar</a>
                <form method="post" action="${ctx}/admin/solicitantes" class="d-inline" onsubmit="return confirm('Excluir este solicitante?')">
                    <input type="hidden" name="acao" value="excluir"><input type="hidden" name="id" value="${o.id}">
                    <button class="btn btn-danger btn-sm"><span class="material-symbols-outlined">delete</span> Excluir</button>
                </form>
            </td>
        </tr>
    </c:forEach>
    <c:if test="${empty lista}"><tr><td colspan="9" class="text-muted">Nenhum solicitante cadastrado.</td></tr></c:if>
    </tbody>
</table></div>

<%@ include file="/WEB-INF/views/inc/rodape.jspf" %>
