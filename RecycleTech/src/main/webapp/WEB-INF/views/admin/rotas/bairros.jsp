<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<c:set var="titulo" value="Bairros da rota"/>
<c:set var="menu" value="rotas"/>
<%@ include file="/WEB-INF/views/inc/topo.jspf" %>

<h2>Bairros da rota - <c:out value="${rota.nome}"/></h2>
<p class="text-muted">${opcoes.diasSemana[rota.diaSemana]}, ${opcoes.turnos[rota.turno]} - veículo ${rota.veiculoPlaca}, motorista <c:out value="${rota.motoristaNome}"/></p>

<form method="post" action="${ctx}/admin/rotas" class="card card-body shadow-sm mb-4">
    <input type="hidden" name="acao" value="addBairro">
    <input type="hidden" name="id" value="${rota.id}">
    <fieldset class="bloco mb-0">
        <legend>Adicionar parada</legend>
        <div class="row g-3 align-items-end">
            <div class="col-md-4"><label class="form-label">Bairro:</label>
                <select class="form-select" name="bairroId" required>
                    <option value="">Selecione um bairro...</option>
                    <c:forEach items="${bairros}" var="b"><option value="${b.id}"><c:out value="${b.nome}"/></option></c:forEach>
                </select></div>
            <div class="col-md-1"><label class="form-label">Ordem:</label>
                <input type="number" class="form-control" name="ordem" value="${proximaOrdem}"></div>
            <div class="col-md-2"><label class="form-label">Horário previsto:</label>
                <input type="time" class="form-control" name="horarioPrevisto"></div>
            <div class="col-md-2"><label class="form-label">Tempo (min):</label>
                <input type="number" class="form-control" name="tempoEstimadoMin"></div>
            <div class="col-md-1"><label class="form-label">Km:</label>
                <input class="form-control" name="distanciaKm"></div>
            <div class="col-md-2"><button class="btn btn-success w-100"><span class="material-symbols-outlined">add</span> Adicionar</button></div>
            <div class="col-12"><input class="form-control" name="observacao" placeholder="Observação (opcional)"></div>
        </div>
    </fieldset>
</form>

<div class="table-responsive"><table class="table tabela-crud bg-white shadow-sm align-middle">
    <thead><tr><th>Ordem</th><th>Bairro</th><th>Horário previsto</th><th>Tempo (min)</th><th>Distância</th><th>Observação</th><th>Ação</th></tr></thead>
    <tbody>
    <c:forEach items="${paradas}" var="rb">
        <tr>
            <td><strong>${rb.ordem}</strong></td>
            <td><c:out value="${rb.bairroNome}"/></td>
            <td class="text-nowrap"><rt:data valor="${rb.horarioPrevisto}"/></td>
            <td>${rb.tempoEstimadoMin}</td>
            <td><fmt:formatNumber value="${rb.distanciaKm}"/> km</td>
            <td><c:out value="${rb.observacao}"/></td>
            <td>
                <form method="post" action="${ctx}/admin/rotas" onsubmit="return confirm('Remover esta parada?')">
                    <input type="hidden" name="acao" value="removerBairro"><input type="hidden" name="id" value="${rota.id}">
                    <input type="hidden" name="rbId" value="${rb.id}">
                    <button class="btn btn-danger btn-sm"><span class="material-symbols-outlined">delete</span> Remover</button>
                </form>
            </td>
        </tr>
    </c:forEach>
    <c:if test="${empty paradas}"><tr><td colspan="7" class="text-muted">Nenhum bairro nesta rota.</td></tr></c:if>
    </tbody>
</table></div>
<a href="${ctx}/admin/rotas" class="btn btn-light border">Voltar</a>

<%@ include file="/WEB-INF/views/inc/rodape.jspf" %>
