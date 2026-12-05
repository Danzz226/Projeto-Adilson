<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<c:set var="titulo" value="Certificado ${coleta.codigoCertificado}"/>
<c:set var="menu" value="certificados"/>
<%@ include file="/WEB-INF/views/inc/topo.jspf" %>

<div class="no-print mb-3">
    <a href="${ctx}/cidadao/certificados" class="btn btn-light border">Voltar</a>
    <button class="btn btn-primary" onclick="window.print()"><span class="material-symbols-outlined">print</span> Imprimir</button>
</div>

<div class="card shadow-sm" style="max-width: 850px">
    <div class="card-body p-5">
        <div class="text-center mb-4">
            <span class="material-symbols-outlined logo" style="font-size:56px">recycling</span>
            <h3>Certificado de Descarte Correto</h3>
            <p class="text-muted">RecycleTech - Nº ${coleta.codigoCertificado}</p>
        </div>
        <p>Certificamos que <strong><c:out value="${coleta.solicitanteNome}"/></strong>
            (<c:out value="${coleta.solicitanteDocumento}"/>) entregou para descarte ambientalmente correto os materiais abaixo,
            recolhidos em <strong><rt:data valor="${coleta.dataColeta}"/></strong>, referentes à solicitação
            <strong>${agendamento.codigoRastreio}</strong>.</p>

        <table class="table table-bordered">
            <thead class="table-light"><tr><th>Material</th><th>Qtd.</th><th>Peso (kg)</th><th>Destino</th></tr></thead>
            <tbody>
            <c:forEach items="${coleta.itens}" var="it">
                <tr>
                    <td><c:out value="${it.materialNome}"/></td>
                    <td>${it.quantidade}</td>
                    <td><fmt:formatNumber value="${it.pesoKg}" minFractionDigits="2"/></td>
                    <td>${opcoes.destinos[it.destino]}</td>
                </tr>
            </c:forEach>
            </tbody>
            <tfoot><tr><th colspan="2" class="text-end">Peso total:</th><th colspan="2"><fmt:formatNumber value="${coleta.pesoTotalKg}" minFractionDigits="2"/> kg</th></tr></tfoot>
        </table>

        <p class="text-muted small mb-0">Emitido em <rt:data valor="${coleta.certificadoEmitidoEm}"/>.
            Responsável pela coleta: <c:out value="${coleta.funcionarioNome}"/>.</p>
    </div>
</div>

<%@ include file="/WEB-INF/views/inc/rodape.jspf" %>
