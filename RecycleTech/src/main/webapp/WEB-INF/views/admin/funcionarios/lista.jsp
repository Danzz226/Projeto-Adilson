<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<c:set var="titulo" value="Funcionários"/>
<c:set var="menu" value="funcionarios"/>
<%@ include file="/WEB-INF/views/inc/topo.jspf" %>

<div class="d-flex justify-content-between align-items-center mb-3">
    <h2>Funcionários - Lista geral</h2>
    <a href="${ctx}/admin/funcionarios?acao=novo" class="btn btn-success"><span class="material-symbols-outlined">add</span> Novo funcionário</a>
</div>

<div class="table-responsive"><table class="table tabela-crud bg-white shadow-sm align-middle">
    <thead><tr><th>#</th><th>Nome</th><th>CPF</th><th>Cargo</th><th>Telefone</th><th>Admissão</th><th>Usuário</th><th>Ativo</th><th>Ações</th></tr></thead>
    <tbody>
    <c:forEach items="${lista}" var="o">
        <tr>
            <td><strong>${o.id}</strong></td>
            <td><c:out value="${o.nome}"/></td>
            <td>${o.cpf}</td>
            <td>${opcoes.cargos[o.cargo]}</td>
            <td><c:out value="${o.telefone}"/></td>
            <td class="text-nowrap"><rt:data valor="${o.dataAdmissao}"/></td>
            <td><c:out value="${o.usuarioLogin}"/></td>
            <td>${o.ativo ? 'Sim' : 'Não'}</td>
            <td class="text-nowrap">
                <a href="${ctx}/admin/funcionarios?acao=editar&id=${o.id}" class="btn btn-warning btn-sm"><span class="material-symbols-outlined">edit</span> Editar</a>
                <form method="post" action="${ctx}/admin/funcionarios" class="d-inline" onsubmit="return confirm('Excluir este funcionário?')">
                    <input type="hidden" name="acao" value="excluir"><input type="hidden" name="id" value="${o.id}">
                    <button class="btn btn-danger btn-sm"><span class="material-symbols-outlined">delete</span> Excluir</button>
                </form>
            </td>
        </tr>
    </c:forEach>
    <c:if test="${empty lista}"><tr><td colspan="9" class="text-muted">Nenhum funcionário cadastrado.</td></tr></c:if>
    </tbody>
</table></div>

<%@ include file="/WEB-INF/views/inc/rodape.jspf" %>
