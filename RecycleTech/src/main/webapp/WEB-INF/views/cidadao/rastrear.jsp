<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<c:set var="titulo" value="Rastrear descarte"/>
<c:set var="menu" value="rastrear"/>
<%@ include file="/WEB-INF/views/inc/topo.jspf" %>

<h2 class="mb-3">Rastrear descarte</h2>

<form method="get" action="${ctx}/cidadao/rastrear" class="card card-body shadow-sm mb-4" style="max-width: 600px">
    <label class="form-label">Código de rastreio:</label>
    <div class="input-group">
        <input class="form-control" name="codigo" value="${fn:escapeXml(codigo)}" placeholder="RTxxxxxxxx" required>
        <button class="btn btn-primary"><span class="material-symbols-outlined">search</span> Rastrear</button>
    </div>
</form>

<c:if test="${not empty agendamento}">
    <div class="card shadow-sm" style="max-width: 900px">
        <div class="card-header bg-white d-flex justify-content-between align-items-center">
            <strong>Solicitação ${agendamento.codigoRastreio}</strong>
            <c:set var="st" value="${agendamento.status}"/><%@ include file="/WEB-INF/views/inc/status.jspf" %>
        </div>
        <div class="card-body">
            <%-- Linha do tempo: solicitada -> agendada -> coletada --%>
            <ul class="list-group mb-3">
                <li class="list-group-item">
                    <span class="material-symbols-outlined text-success">check_circle</span>
                    Solicitação enviada em <rt:data valor="${agendamento.dataSolicitacao}"/></li>
                <li class="list-group-item">
                    <c:choose>
                        <c:when test="${agendamento.status == 'cancelado'}">
                            <span class="material-symbols-outlined text-secondary">cancel</span> Solicitação cancelada</c:when>
                        <c:when test="${agendamento.status == 'pendente'}">
                            <span class="material-symbols-outlined text-warning">schedule</span> Aguardando confirmação da rota</c:when>
                        <c:otherwise>
                            <span class="material-symbols-outlined text-success">check_circle</span>
                            Coleta agendada para <rt:data valor="${agendamento.dataAgendada}"/> (${opcoes.turnos[agendamento.turnoPreferido]})
                            - rota <c:out value="${agendamento.rotaNome}"/></c:otherwise>
                    </c:choose>
                </li>
                <li class="list-group-item">
                    <c:choose>
                        <c:when test="${not empty coleta}">
                            <span class="material-symbols-outlined text-success">check_circle</span>
                            Coletado em <rt:data valor="${coleta.dataColeta}"/> -
                            <fmt:formatNumber value="${coleta.pesoTotalKg}" minFractionDigits="2"/> kg
                            <c:if test="${not empty coleta.codigoCertificado}">
                                - <a href="${ctx}/cidadao/certificados?codigo=${coleta.codigoCertificado}">ver certificado ${coleta.codigoCertificado}</a>
                            </c:if>
                        </c:when>
                        <c:otherwise><span class="material-symbols-outlined text-muted">radio_button_unchecked</span> Coleta ainda não realizada</c:otherwise>
                    </c:choose>
                </li>
            </ul>
            <p class="mb-1"><strong>Endereço:</strong> <c:out value="${agendamento.logradouro}, ${agendamento.numero} - ${agendamento.bairroNome}"/></p>
            <p class="mb-0"><strong>Itens:</strong> <c:out value="${agendamento.descricaoItens}"/></p>
        </div>
    </div>
</c:if>

<%@ include file="/WEB-INF/views/inc/rodape.jspf" %>
