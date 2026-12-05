<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<c:set var="titulo" value="Rotas"/>
<c:set var="menu" value="rotas"/>
<%@ include file="/WEB-INF/views/inc/topo.jspf" %>

<div class="d-flex justify-content-between align-items-center mb-3">
    <h2>Rotas de coleta - Lista geral</h2>
    <a href="${ctx}/admin/rotas?acao=novo" class="btn btn-success"><span class="material-symbols-outlined">add</span> Nova rota</a>
</div>

<div class="table-responsive"><table class="table tabela-crud bg-white shadow-sm align-middle">
    <thead><tr><th>#</th><th>Nome</th><th>Dia</th><th>Turno</th><th>Horário</th><th>Veículo</th><th>Motorista</th><th>Distância</th><th>Ativo</th><th>Ações</th></tr></thead>
    <tbody>
    <c:forEach items="${lista}" var="o">
        <tr>
            <td><strong>${o.id}</strong></td>
            <td><c:out value="${o.nome}"/></td>
            <td>${opcoes.diasSemana[o.diaSemana]}</td>
            <td>${opcoes.turnos[o.turno]}</td>
            <td class="text-nowrap"><rt:data valor="${o.horarioInicio}"/> - <rt:data valor="${o.horarioFim}"/></td>
            <td>${o.veiculoPlaca}</td>
            <td><c:out value="${o.motoristaNome}"/></td>
            <td><fmt:formatNumber value="${o.distanciaKm}"/> km</td>
            <td>${o.ativo ? 'Sim' : 'Não'}</td>
            <td class="text-nowrap">
                <a href="${ctx}/admin/rotas?acao=bairros&id=${o.id}" class="btn btn-primary btn-sm"><span class="material-symbols-outlined">map</span> Bairros</a>
                <a href="${ctx}/admin/rotas?acao=editar&id=${o.id}" class="btn btn-warning btn-sm"><span class="material-symbols-outlined">edit</span> Editar</a>
                <form method="post" action="${ctx}/admin/rotas" class="d-inline" onsubmit="return confirm('Excluir esta rota?')">
                    <input type="hidden" name="acao" value="excluir"><input type="hidden" name="id" value="${o.id}">
                    <button class="btn btn-danger btn-sm"><span class="material-symbols-outlined">delete</span> Excluir</button>
                </form>
            </td>
        </tr>
    </c:forEach>
    <c:if test="${empty lista}"><tr><td colspan="10" class="text-muted">Nenhuma rota cadastrada.</td></tr></c:if>
    </tbody>
</table></div>

<%@ include file="/WEB-INF/views/inc/rodape.jspf" %>
