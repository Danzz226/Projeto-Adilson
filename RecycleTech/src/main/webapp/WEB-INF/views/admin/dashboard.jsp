<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<c:set var="titulo" value="Painel"/>
<c:set var="menu" value="painel"/>
<%@ include file="/WEB-INF/views/inc/topo.jspf" %>

<h2 class="mb-4">Painel administrativo</h2>

<div class="row g-3 mb-4">
    <div class="col-md-3"><div class="card border-warning"><div class="card-body">
        <span class="material-symbols-outlined text-warning">pending_actions</span> Pendentes
        <h3 class="mb-0">${resumo.pendentes}</h3></div></div></div>
    <div class="col-md-3"><div class="card border-primary"><div class="card-body">
        <span class="material-symbols-outlined text-primary">event_available</span> Agendados
        <h3 class="mb-0">${resumo.agendados}</h3></div></div></div>
    <div class="col-md-3"><div class="card border-success"><div class="card-body">
        <span class="material-symbols-outlined text-success">task_alt</span> Coletas realizadas
        <h3 class="mb-0">${resumo.coletas}</h3></div></div></div>
    <div class="col-md-3"><div class="card border-dark"><div class="card-body">
        <span class="material-symbols-outlined">scale</span> Total recolhido
        <h3 class="mb-0"><fmt:formatNumber value="${resumo.pesoTotal}" maxFractionDigits="1"/> kg</h3></div></div></div>
    <div class="col-md-4"><div class="card"><div class="card-body">
        <span class="material-symbols-outlined">location_on</span> Ecopontos ativos: <strong>${resumo.ecopontos}</strong></div></div></div>
    <div class="col-md-4"><div class="card"><div class="card-body">
        <span class="material-symbols-outlined">route</span> Rotas ativas: <strong>${resumo.rotas}</strong></div></div></div>
    <div class="col-md-4"><div class="card"><div class="card-body">
        <span class="material-symbols-outlined">group</span> Solicitantes: <strong>${resumo.solicitantes}</strong></div></div></div>
</div>

<div class="row g-4">
    <div class="col-lg-5">
        <div class="card"><div class="card-header bg-white"><strong>Peso recolhido por categoria</strong></div>
            <div class="card-body">
                <c:if test="${empty pesoPorCategoria}"><p class="text-muted mb-0">Nenhuma coleta registrada ainda.</p></c:if>
                <c:forEach items="${pesoPorCategoria}" var="p">
                    <div class="d-flex justify-content-between small">
                        <span>${opcoes.categorias[p.key]}</span>
                        <span><fmt:formatNumber value="${p.value}" maxFractionDigits="1"/> kg</span>
                    </div>
                    <div class="progress mb-2" style="height: 8px">
                        <div class="progress-bar bg-success" style="width: ${resumo.pesoTotal > 0 ? p.value * 100 / resumo.pesoTotal : 0}%"></div>
                    </div>
                </c:forEach>
            </div>
        </div>
    </div>
    <div class="col-lg-7">
        <div class="card"><div class="card-header bg-white d-flex justify-content-between">
            <strong>Solicitações pendentes</strong>
            <a href="${ctx}/admin/agendamentos?status=pendente" class="small">Ver todas</a></div>
            <div class="card-body p-0">
                <div class="table-responsive"><table class="table tabela-crud mb-0">
                    <thead><tr><th>Código</th><th>Solicitante</th><th>Data</th><th>Bairro</th><th></th></tr></thead>
                    <tbody>
                    <c:forEach items="${pendentes}" var="a">
                        <tr>
                            <td>${a.codigoRastreio}</td>
                            <td><c:out value="${a.solicitanteNome}"/></td>
                            <td class="text-nowrap"><rt:data valor="${a.dataAgendada}"/></td>
                            <td><c:out value="${a.bairroNome}"/></td>
                            <td><a class="btn btn-warning btn-sm" href="${ctx}/admin/agendamentos?acao=editar&id=${a.id}">Editar</a></td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty pendentes}"><tr><td colspan="5" class="text-muted">Nenhuma solicitação pendente.</td></tr></c:if>
                    </tbody>
                </table></div>
            </div>
        </div>
    </div>
</div>

<%@ include file="/WEB-INF/views/inc/rodape.jspf" %>
