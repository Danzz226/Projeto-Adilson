<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<c:set var="titulo" value="Pontos de coleta"/>
<c:set var="menu" value="pontos"/>
<%@ include file="/WEB-INF/views/inc/topo.jspf" %>

<div class="d-flex justify-content-between align-items-center mb-3">
    <h2>Pontos de coleta (ecopontos) - Lista geral</h2>
    <a href="${ctx}/admin/pontos?acao=novo" class="btn btn-success"><span class="material-symbols-outlined">add</span> Novo ponto</a>
</div>

<div class="table-responsive"><table class="table tabela-crud bg-white shadow-sm align-middle">
    <thead><tr><th>#</th><th>Nome</th><th>Endereço</th><th>Bairro</th><th>Horário</th><th>Dias</th><th>Ativo</th><th>Ações</th></tr></thead>
    <tbody>
    <c:forEach items="${lista}" var="o">
        <tr>
            <td><strong>${o.id}</strong></td>
            <td><c:out value="${o.nome}"/></td>
            <td><c:out value="${o.logradouro}, ${o.numero}"/></td>
            <td><c:out value="${o.bairroNome}"/></td>
            <td class="text-nowrap"><rt:data valor="${o.horarioAbertura}"/> às <rt:data valor="${o.horarioFechamento}"/></td>
            <td><c:out value="${o.diasFuncionamento}"/></td>
            <td>${o.ativo ? 'Sim' : 'Não'}</td>
            <td class="text-nowrap">
                <a href="${ctx}/admin/pontos?acao=materiais&id=${o.id}" class="btn btn-primary btn-sm" title="Materiais aceitos"><span class="material-symbols-outlined">inventory_2</span> Materiais</a>
                <a href="${ctx}/admin/pontos?acao=editar&id=${o.id}" class="btn btn-warning btn-sm"><span class="material-symbols-outlined">edit</span> Editar</a>
                <form method="post" action="${ctx}/admin/pontos" class="d-inline" onsubmit="return confirm('Excluir este ponto de coleta?')">
                    <input type="hidden" name="acao" value="excluir"><input type="hidden" name="id" value="${o.id}">
                    <button class="btn btn-danger btn-sm"><span class="material-symbols-outlined">delete</span> Excluir</button>
                </form>
            </td>
        </tr>
    </c:forEach>
    <c:if test="${empty lista}"><tr><td colspan="8" class="text-muted">Nenhum ponto de coleta cadastrado.</td></tr></c:if>
    </tbody>
</table></div>

<%@ include file="/WEB-INF/views/inc/rodape.jspf" %>
