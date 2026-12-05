<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<c:set var="titulo" value="Meu painel"/>
<c:set var="menu" value="painel"/>
<%@ include file="/WEB-INF/views/inc/topo.jspf" %>

<div class="d-flex justify-content-between align-items-center mb-4">
    <h2>Olá, <c:out value="${sessionScope.usuarioLogado.nomeExibicao}"/>!</h2>
    <a href="${ctx}/cidadao/solicitacoes?acao=nova" class="btn btn-success"><span class="material-symbols-outlined">add</span> Solicitar coleta</a>
</div>

<div class="row g-3 mb-4">
    <div class="col-md-3"><div class="card"><div class="card-body">
        <span class="material-symbols-outlined">list_alt</span> Solicitações<h3 class="mb-0">${resumo.solicitacoes}</h3></div></div></div>
    <div class="col-md-3"><div class="card border-warning"><div class="card-body">
        <span class="material-symbols-outlined text-warning">pending_actions</span> Em andamento<h3 class="mb-0">${resumo.emAndamento}</h3></div></div></div>
    <div class="col-md-3"><div class="card border-success"><div class="card-body">
        <span class="material-symbols-outlined text-success">workspace_premium</span> Certificados<h3 class="mb-0">${resumo.certificados}</h3></div></div></div>
    <div class="col-md-3"><div class="card border-dark"><div class="card-body">
        <span class="material-symbols-outlined">scale</span> Já descartado<h3 class="mb-0"><fmt:formatNumber value="${resumo.pesoTotal}" maxFractionDigits="1"/> kg</h3></div></div></div>
</div>

<div class="card">
    <div class="card-header bg-white d-flex justify-content-between">
        <strong>Últimas solicitações</strong><a href="${ctx}/cidadao/solicitacoes" class="small">Ver todas</a>
    </div>
    <div class="card-body p-0">
        <div class="table-responsive"><table class="table tabela-crud mb-0 align-middle">
            <thead><tr><th>Código</th><th>Data</th><th>Itens</th><th>Status</th><th></th></tr></thead>
            <tbody>
            <c:forEach items="${solicitacoes}" var="a">
                <tr>
                    <td>${a.codigoRastreio}</td>
                    <td class="text-nowrap"><rt:data valor="${a.dataAgendada}"/></td>
                    <td><c:out value="${a.descricaoItens}"/></td>
                    <td><c:set var="st" value="${a.status}"/><%@ include file="/WEB-INF/views/inc/status.jspf" %></td>
                    <td><a href="${ctx}/cidadao/rastrear?codigo=${a.codigoRastreio}" class="btn btn-primary btn-sm"><span class="material-symbols-outlined">search</span> Rastrear</a></td>
                </tr>
            </c:forEach>
            <c:if test="${empty solicitacoes}"><tr><td colspan="5" class="text-muted">Você ainda não fez nenhuma solicitação.</td></tr></c:if>
            </tbody>
        </table></div>
    </div>
</div>

<%@ include file="/WEB-INF/views/inc/rodape.jspf" %>
