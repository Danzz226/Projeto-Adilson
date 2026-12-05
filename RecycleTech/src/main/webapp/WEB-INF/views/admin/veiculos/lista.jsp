<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<c:set var="titulo" value="Veículos"/>
<c:set var="menu" value="veiculos"/>
<%@ include file="/WEB-INF/views/inc/topo.jspf" %>

<div class="d-flex justify-content-between align-items-center mb-3">
    <h2>Veículos - Lista geral</h2>
    <a href="${ctx}/admin/veiculos?acao=novo" class="btn btn-success"><span class="material-symbols-outlined">add</span> Novo veículo</a>
</div>

<div class="table-responsive"><table class="table tabela-crud bg-white shadow-sm align-middle">
    <thead><tr><th>#</th><th>Placa</th><th>Marca/Modelo</th><th>Ano</th><th>Tipo</th><th>Capacidade</th><th>Km</th><th>Últ. manutenção</th><th>Ativo</th><th>Ações</th></tr></thead>
    <tbody>
    <c:forEach items="${lista}" var="o">
        <tr>
            <td><strong>${o.id}</strong></td>
            <td>${o.placa}</td>
            <td><c:out value="${o.marca} ${o.modelo}"/></td>
            <td>${o.ano}</td>
            <td>${opcoes.tiposVeiculo[o.tipo]}</td>
            <td><fmt:formatNumber value="${o.capacidadeKg}"/> kg</td>
            <td><fmt:formatNumber value="${o.kmAtual}"/></td>
            <td class="text-nowrap"><rt:data valor="${o.dataUltimaManutencao}"/></td>
            <td>${o.ativo ? 'Sim' : 'Não'}</td>
            <td class="text-nowrap">
                <a href="${ctx}/admin/veiculos?acao=editar&id=${o.id}" class="btn btn-warning btn-sm"><span class="material-symbols-outlined">edit</span> Editar</a>
                <form method="post" action="${ctx}/admin/veiculos" class="d-inline" onsubmit="return confirm('Excluir este veículo?')">
                    <input type="hidden" name="acao" value="excluir"><input type="hidden" name="id" value="${o.id}">
                    <button class="btn btn-danger btn-sm"><span class="material-symbols-outlined">delete</span> Excluir</button>
                </form>
            </td>
        </tr>
    </c:forEach>
    <c:if test="${empty lista}"><tr><td colspan="10" class="text-muted">Nenhum veículo cadastrado.</td></tr></c:if>
    </tbody>
</table></div>

<%@ include file="/WEB-INF/views/inc/rodape.jspf" %>
