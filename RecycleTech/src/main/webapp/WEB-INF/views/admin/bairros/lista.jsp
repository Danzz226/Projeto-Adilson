<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<c:set var="titulo" value="Bairros"/>
<c:set var="menu" value="bairros"/>
<%@ include file="/WEB-INF/views/inc/topo.jspf" %>

<div class="d-flex justify-content-between align-items-center mb-3">
    <h2>Bairros - Lista geral</h2>
    <a href="${ctx}/admin/bairros?acao=novo" class="btn btn-success"><span class="material-symbols-outlined">add</span> Novo bairro</a>
</div>

<div class="table-responsive"><table class="table tabela-crud bg-white shadow-sm align-middle">
    <thead><tr><th>#</th><th>Nome</th><th>Região</th><th>Cidade/UF</th><th>Faixa de CEP</th><th>População</th><th>Ativo</th><th>Ações</th></tr></thead>
    <tbody>
    <c:forEach items="${lista}" var="o">
        <tr>
            <td><strong>${o.id}</strong></td>
            <td><c:out value="${o.nome}"/></td>
            <td>${o.regiao}</td>
            <td><c:out value="${o.cidade}"/>/${o.uf}</td>
            <td>${o.cepInicial} a ${o.cepFinal}</td>
            <td><fmt:formatNumber value="${o.populacaoEstimada}"/></td>
            <td>${o.ativo ? 'Sim' : 'Não'}</td>
            <td class="text-nowrap">
                <a href="${ctx}/admin/bairros?acao=editar&id=${o.id}" class="btn btn-warning btn-sm"><span class="material-symbols-outlined">edit</span> Editar</a>
                <form method="post" action="${ctx}/admin/bairros" class="d-inline" onsubmit="return confirm('Excluir este bairro?')">
                    <input type="hidden" name="acao" value="excluir"><input type="hidden" name="id" value="${o.id}">
                    <button class="btn btn-danger btn-sm"><span class="material-symbols-outlined">delete</span> Excluir</button>
                </form>
            </td>
        </tr>
    </c:forEach>
    <c:if test="${empty lista}"><tr><td colspan="8" class="text-muted">Nenhum bairro cadastrado.</td></tr></c:if>
    </tbody>
</table></div>

<%@ include file="/WEB-INF/views/inc/rodape.jspf" %>
