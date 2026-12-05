<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<c:set var="titulo" value="Consultar coleta"/>
<c:set var="menu" value="coletas"/>
<%@ include file="/WEB-INF/views/inc/topo.jspf" %>

<div class="d-flex justify-content-between align-items-center mb-3">
    <h2>Coleta nº ${coleta.id}</h2>
    <div>
        <c:choose>
            <c:when test="${empty coleta.codigoCertificado}">
                <form method="post" action="${ctx}/admin/coletas" class="d-inline">
                    <input type="hidden" name="acao" value="certificado"><input type="hidden" name="id" value="${coleta.id}">
                    <button class="btn btn-success"><span class="material-symbols-outlined">workspace_premium</span> Emitir certificado</button>
                </form>
            </c:when>
            <c:otherwise>
                <span class="badge bg-success fs-6">Certificado ${coleta.codigoCertificado}</span>
            </c:otherwise>
        </c:choose>
        <a href="${ctx}/admin/coletas?acao=editar&id=${coleta.id}" class="btn btn-warning"><span class="material-symbols-outlined">edit</span> Editar</a>
    </div>
</div>

<div class="card card-body shadow-sm mb-4">
    <div class="row">
        <div class="col-md-4"><strong>Data:</strong> <rt:data valor="${coleta.dataColeta}"/>
            (<rt:data valor="${coleta.horaInicio}"/> - <rt:data valor="${coleta.horaFim}"/>)</div>
        <div class="col-md-4"><strong>Agendamento:</strong> ${empty coleta.codigoRastreio ? 'Coleta avulsa' : coleta.codigoRastreio}</div>
        <div class="col-md-4"><strong>Solicitante:</strong> <c:out value="${coleta.solicitanteNome}"/></div>
        <div class="col-md-4"><strong>Rota:</strong> <c:out value="${coleta.rotaNome}"/></div>
        <div class="col-md-4"><strong>Funcionário:</strong> <c:out value="${coleta.funcionarioNome}"/></div>
        <div class="col-md-4"><strong>Peso total:</strong> <fmt:formatNumber value="${coleta.pesoTotalKg}" minFractionDigits="2"/> kg</div>
        <c:if test="${not empty coleta.observacao}"><div class="col-12 mt-2"><strong>Observação:</strong> <c:out value="${coleta.observacao}"/></div></c:if>
    </div>
</div>

<form method="post" action="${ctx}/admin/coletas" class="card card-body shadow-sm mb-4">
    <input type="hidden" name="acao" value="addItem">
    <input type="hidden" name="id" value="${coleta.id}">
    <fieldset class="bloco mb-0">
        <legend>Adicionar item</legend>
        <div class="row g-2 align-items-end">
            <div class="col-md-3"><label class="form-label">Material:</label>
                <select class="form-select" name="materialId" required>
                    <option value="">Selecione um material...</option>
                    <c:forEach items="${materiais}" var="m"><option value="${m.id}"><c:out value="${m.nome}"/></option></c:forEach>
                </select></div>
            <div class="col-md-2"><label class="form-label">Peso (kg):</label>
                <input class="form-control" name="pesoKg" required></div>
            <div class="col-md-1"><label class="form-label">Qtd.:</label>
                <input type="number" class="form-control" name="quantidade" value="1" min="1"></div>
            <div class="col-md-2"><label class="form-label">Condição:</label>
                <select class="form-select" name="condicao">
                    <c:forEach items="${opcoes.condicoes}" var="op"><option value="${op.key}">${op.value}</option></c:forEach>
                </select></div>
            <div class="col-md-2"><label class="form-label">Destino:</label>
                <select class="form-select" name="destino">
                    <c:forEach items="${opcoes.destinos}" var="op"><option value="${op.key}">${op.value}</option></c:forEach>
                </select></div>
            <div class="col-md-2"><label class="form-label">Valor (R$):</label>
                <input class="form-control" name="valorEstimado"></div>
            <div class="col-md-10"><input class="form-control" name="observacao" placeholder="Observação (opcional)"></div>
            <div class="col-md-2"><button class="btn btn-success w-100"><span class="material-symbols-outlined">add</span> Adicionar</button></div>
        </div>
    </fieldset>
</form>

<div class="table-responsive"><table class="table tabela-crud bg-white shadow-sm align-middle">
    <thead><tr><th>Material</th><th>Categoria</th><th>Qtd.</th><th>Peso (kg)</th><th>Condição</th><th>Destino</th><th>Valor</th><th>Ação</th></tr></thead>
    <tbody>
    <c:forEach items="${coleta.itens}" var="it">
        <tr>
            <td><c:out value="${it.materialNome}"/></td>
            <td>${opcoes.categorias[it.materialCategoria]}</td>
            <td>${it.quantidade}</td>
            <td><fmt:formatNumber value="${it.pesoKg}" minFractionDigits="2"/></td>
            <td>${opcoes.condicoes[it.condicao]}</td>
            <td>${opcoes.destinos[it.destino]}</td>
            <td><fmt:formatNumber value="${it.valorEstimado}" type="currency"/></td>
            <td>
                <form method="post" action="${ctx}/admin/coletas" onsubmit="return confirm('Remover este item?')">
                    <input type="hidden" name="acao" value="removerItem"><input type="hidden" name="id" value="${coleta.id}">
                    <input type="hidden" name="itemId" value="${it.id}">
                    <button class="btn btn-danger btn-sm"><span class="material-symbols-outlined">delete</span> Remover</button>
                </form>
            </td>
        </tr>
    </c:forEach>
    <c:if test="${empty coleta.itens}"><tr><td colspan="8" class="text-muted">Nenhum item nesta coleta.</td></tr></c:if>
    </tbody>
    <tfoot><tr><th colspan="3" class="text-end">Peso total:</th><th colspan="5"><fmt:formatNumber value="${coleta.pesoTotalKg}" minFractionDigits="2"/> kg</th></tr></tfoot>
</table></div>
<a href="${ctx}/admin/coletas" class="btn btn-light border">Voltar</a>

<%@ include file="/WEB-INF/views/inc/rodape.jspf" %>
