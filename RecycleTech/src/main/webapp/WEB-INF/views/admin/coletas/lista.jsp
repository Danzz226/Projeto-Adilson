<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<c:set var="titulo" value="Coletas"/>
<c:set var="menu" value="coletas"/>
<%@ include file="/WEB-INF/views/inc/topo.jspf" %>

<div class="d-flex justify-content-between align-items-center mb-3">
    <h2>Coletas (lançamentos) - Lista geral</h2>
    <a href="${ctx}/admin/coletas?acao=novo" class="btn btn-success"><span class="material-symbols-outlined">add</span> Novo lançamento</a>
</div>

<div class="table-responsive"><table class="table tabela-crud bg-white shadow-sm align-middle">
    <thead><tr><th>#</th><th>Data</th><th>Agendamento</th><th>Solicitante</th><th>Rota</th><th>Funcionário</th><th>Peso total</th><th>Certificado</th><th>Ações</th></tr></thead>
    <tbody>
    <c:forEach items="${lista}" var="o">
        <tr>
            <td><strong>${o.id}</strong></td>
            <td class="text-nowrap"><rt:data valor="${o.dataColeta}"/></td>
            <td>${empty o.codigoRastreio ? '-' : o.codigoRastreio}</td>
            <td><c:out value="${o.solicitanteNome}"/></td>
            <td><c:out value="${o.rotaNome}"/></td>
            <td><c:out value="${o.funcionarioNome}"/></td>
            <td><fmt:formatNumber value="${o.pesoTotalKg}" minFractionDigits="2"/> kg</td>
            <td>${empty o.codigoCertificado ? '<span class="text-muted">Não emitido</span>' : o.codigoCertificado}</td>
            <td class="text-nowrap">
                <a href="${ctx}/admin/coletas?acao=ver&id=${o.id}" class="btn btn-primary btn-sm"><span class="material-symbols-outlined">zoom_in</span> Consultar</a>
                <a href="${ctx}/admin/coletas?acao=editar&id=${o.id}" class="btn btn-warning btn-sm"><span class="material-symbols-outlined">edit</span> Editar</a>
                <form method="post" action="${ctx}/admin/coletas" class="d-inline" onsubmit="return confirm('Excluir esta coleta e seus itens?')">
                    <input type="hidden" name="acao" value="excluir"><input type="hidden" name="id" value="${o.id}">
                    <button class="btn btn-danger btn-sm"><span class="material-symbols-outlined">delete</span> Excluir</button>
                </form>
            </td>
        </tr>
    </c:forEach>
    <c:if test="${empty lista}"><tr><td colspan="9" class="text-muted">Nenhuma coleta registrada.</td></tr></c:if>
    </tbody>
</table></div>

<%@ include file="/WEB-INF/views/inc/rodape.jspf" %>
