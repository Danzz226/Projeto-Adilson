<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<c:set var="titulo" value="Meus certificados"/>
<c:set var="menu" value="certificados"/>
<%@ include file="/WEB-INF/views/inc/topo.jspf" %>

<h2 class="mb-3">Meus certificados de descarte</h2>

<div class="table-responsive"><table class="table tabela-crud bg-white shadow-sm align-middle">
    <thead><tr><th>Certificado</th><th>Solicitação</th><th>Data da coleta</th><th>Peso total</th><th>Emitido em</th><th>Ação</th></tr></thead>
    <tbody>
    <c:forEach items="${lista}" var="c">
        <tr>
            <td><strong>${c.codigoCertificado}</strong></td>
            <td>${c.codigoRastreio}</td>
            <td class="text-nowrap"><rt:data valor="${c.dataColeta}"/></td>
            <td><fmt:formatNumber value="${c.pesoTotalKg}" minFractionDigits="2"/> kg</td>
            <td class="text-nowrap"><rt:data valor="${c.certificadoEmitidoEm}"/></td>
            <td><a href="${ctx}/cidadao/certificados?codigo=${c.codigoCertificado}" class="btn btn-primary btn-sm"><span class="material-symbols-outlined">zoom_in</span> Ver</a></td>
        </tr>
    </c:forEach>
    <c:if test="${empty lista}"><tr><td colspan="6" class="text-muted">Nenhum certificado emitido ainda.</td></tr></c:if>
    </tbody>
</table></div>

<%@ include file="/WEB-INF/views/inc/rodape.jspf" %>
