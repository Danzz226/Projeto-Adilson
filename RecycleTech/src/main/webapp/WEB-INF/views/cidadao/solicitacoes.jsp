<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<c:set var="titulo" value="Minhas solicitações"/>
<c:set var="menu" value="solicitacoes"/>
<%@ include file="/WEB-INF/views/inc/topo.jspf" %>

<div class="d-flex justify-content-between align-items-center mb-3">
    <h2>Minhas solicitações</h2>
    <a href="${ctx}/cidadao/solicitacoes?acao=nova" class="btn btn-success"><span class="material-symbols-outlined">add</span> Nova solicitação</a>
</div>

<div class="table-responsive"><table class="table tabela-crud bg-white shadow-sm align-middle">
    <thead><tr><th>Código</th><th>Solicitada em</th><th>Data da coleta</th><th>Turno</th><th>Itens</th><th>Peso est.</th><th>Status</th><th>Ações</th></tr></thead>
    <tbody>
    <c:forEach items="${lista}" var="a">
        <tr>
            <td><strong>${a.codigoRastreio}</strong></td>
            <td class="text-nowrap"><rt:data valor="${a.dataSolicitacao}"/></td>
            <td class="text-nowrap"><rt:data valor="${a.dataAgendada}"/></td>
            <td>${opcoes.turnos[a.turnoPreferido]}</td>
            <td><c:out value="${a.descricaoItens}"/></td>
            <td><fmt:formatNumber value="${a.pesoEstimadoKg}"/> kg</td>
            <td><c:set var="st" value="${a.status}"/><%@ include file="/WEB-INF/views/inc/status.jspf" %></td>
            <td class="text-nowrap">
                <a href="${ctx}/cidadao/rastrear?codigo=${a.codigoRastreio}" class="btn btn-primary btn-sm"><span class="material-symbols-outlined">search</span> Rastrear</a>
                <c:if test="${a.status == 'pendente' or a.status == 'agendado'}">
                    <form method="post" action="${ctx}/cidadao/solicitacoes" class="d-inline" onsubmit="return confirm('Cancelar esta solicitação?')">
                        <input type="hidden" name="acao" value="cancelar"><input type="hidden" name="id" value="${a.id}">
                        <button class="btn btn-danger btn-sm"><span class="material-symbols-outlined">block</span> Cancelar</button>
                    </form>
                </c:if>
            </td>
        </tr>
    </c:forEach>
    <c:if test="${empty lista}"><tr><td colspan="8" class="text-muted">Você ainda não fez nenhuma solicitação.</td></tr></c:if>
    </tbody>
</table></div>

<%@ include file="/WEB-INF/views/inc/rodape.jspf" %>
