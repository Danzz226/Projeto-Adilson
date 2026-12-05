<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<c:set var="titulo" value="Materiais"/>
<c:set var="menu" value="materiais"/>
<%@ include file="/WEB-INF/views/inc/topo.jspf" %>

<div class="d-flex justify-content-between align-items-center mb-3">
    <h2>Materiais - Lista geral</h2>
    <a href="${ctx}/admin/materiais?acao=novo" class="btn btn-success"><span class="material-symbols-outlined">add</span> Novo material</a>
</div>

<div class="table-responsive"><table class="table tabela-crud bg-white shadow-sm align-middle">
    <thead><tr><th>#</th><th>Código</th><th>Nome</th><th>Categoria</th><th>Unidade</th><th>Perigoso</th><th>R$/kg</th><th>Ativo</th><th>Ações</th></tr></thead>
    <tbody>
    <c:forEach items="${lista}" var="o">
        <tr>
            <td><strong>${o.id}</strong></td>
            <td>${o.codigo}</td>
            <td><c:out value="${o.nome}"/></td>
            <td>${opcoes.categorias[o.categoria]}</td>
            <td>${o.unidadeMedida}</td>
            <td>${o.perigoso ? '<span class="badge bg-danger">Sim</span>' : 'Não'}</td>
            <td><fmt:formatNumber value="${o.valorReferenciaKg}" type="currency"/></td>
            <td>${o.ativo ? 'Sim' : 'Não'}</td>
            <td class="text-nowrap">
                <a href="${ctx}/admin/materiais?acao=editar&id=${o.id}" class="btn btn-warning btn-sm"><span class="material-symbols-outlined">edit</span> Editar</a>
                <form method="post" action="${ctx}/admin/materiais" class="d-inline" onsubmit="return confirm('Excluir este material?')">
                    <input type="hidden" name="acao" value="excluir"><input type="hidden" name="id" value="${o.id}">
                    <button class="btn btn-danger btn-sm"><span class="material-symbols-outlined">delete</span> Excluir</button>
                </form>
            </td>
        </tr>
    </c:forEach>
    <c:if test="${empty lista}"><tr><td colspan="9" class="text-muted">Nenhum material cadastrado.</td></tr></c:if>
    </tbody>
</table></div>

<%@ include file="/WEB-INF/views/inc/rodape.jspf" %>
