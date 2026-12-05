<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<c:set var="titulo" value="Agendamentos"/>
<c:set var="menu" value="agendamentos"/>
<%@ include file="/WEB-INF/views/inc/topo.jspf" %>

<div class="d-flex justify-content-between align-items-center mb-3">
    <h2>Agendamentos - Lista geral</h2>
    <a href="${ctx}/admin/agendamentos?acao=novo" class="btn btn-success"><span class="material-symbols-outlined">add</span> Novo agendamento</a>
</div>

<!-- Filtro por status -->
<div class="mb-3">
    <a href="${ctx}/admin/agendamentos" class="btn btn-sm ${empty filtroStatus ? 'btn-dark' : 'btn-outline-dark'}">Todos</a>
    <c:forEach items="${opcoes.statusAgendamento}" var="st">
        <a href="${ctx}/admin/agendamentos?status=${st.key}" class="btn btn-sm ${filtroStatus == st.key ? 'btn-dark' : 'btn-outline-dark'}">${st.value}</a>
    </c:forEach>
</div>

<div class="table-responsive"><table class="table tabela-crud bg-white shadow-sm align-middle">
    <thead><tr><th>#</th><th>Código</th><th>Solicitante</th><th>Data</th><th>Turno</th><th>Bairro</th><th>Rota</th><th>Status</th><th>Ações</th></tr></thead>
    <tbody>
    <c:forEach items="${lista}" var="o">
        <tr>
            <td><strong>${o.id}</strong></td>
            <td>${o.codigoRastreio}</td>
            <td><c:out value="${o.solicitanteNome}"/></td>
            <td class="text-nowrap"><rt:data valor="${o.dataAgendada}"/></td>
            <td>${opcoes.turnos[o.turnoPreferido]}</td>
            <td><c:out value="${o.bairroNome}"/></td>
            <td><c:out value="${empty o.rotaNome ? '-' : o.rotaNome}"/></td>
            <td>
                <c:choose>
                    <c:when test="${o.status == 'pendente'}"><span class="badge bg-warning text-dark">Pendente</span></c:when>
                    <c:when test="${o.status == 'agendado'}"><span class="badge bg-primary">Agendado</span></c:when>
                    <c:when test="${o.status == 'concluido'}"><span class="badge bg-success">Concluído</span></c:when>
                    <c:otherwise><span class="badge bg-secondary">Cancelado</span></c:otherwise>
                </c:choose>
            </td>
            <td class="text-nowrap">
                <c:if test="${o.status == 'pendente' and not empty o.rotaId}">
                    <form method="post" action="${ctx}/admin/agendamentos" class="d-inline">
                        <input type="hidden" name="acao" value="status"><input type="hidden" name="id" value="${o.id}">
                        <input type="hidden" name="status" value="agendado">
                        <button class="btn btn-success btn-sm" title="Confirmar agendamento"><span class="material-symbols-outlined">check</span></button>
                    </form>
                </c:if>
                <c:if test="${o.status == 'pendente' or o.status == 'agendado'}">
                    <form method="post" action="${ctx}/admin/agendamentos" class="d-inline" onsubmit="return confirm('Cancelar este agendamento?')">
                        <input type="hidden" name="acao" value="status"><input type="hidden" name="id" value="${o.id}">
                        <input type="hidden" name="status" value="cancelado">
                        <button class="btn btn-secondary btn-sm" title="Cancelar"><span class="material-symbols-outlined">block</span></button>
                    </form>
                </c:if>
                <a href="${ctx}/admin/agendamentos?acao=editar&id=${o.id}" class="btn btn-warning btn-sm"><span class="material-symbols-outlined">edit</span> Editar</a>
                <form method="post" action="${ctx}/admin/agendamentos" class="d-inline" onsubmit="return confirm('Excluir este agendamento?')">
                    <input type="hidden" name="acao" value="excluir"><input type="hidden" name="id" value="${o.id}">
                    <button class="btn btn-danger btn-sm"><span class="material-symbols-outlined">delete</span> Excluir</button>
                </form>
            </td>
        </tr>
    </c:forEach>
    <c:if test="${empty lista}"><tr><td colspan="9" class="text-muted">Nenhum agendamento encontrado.</td></tr></c:if>
    </tbody>
</table></div>

<%@ include file="/WEB-INF/views/inc/rodape.jspf" %>
