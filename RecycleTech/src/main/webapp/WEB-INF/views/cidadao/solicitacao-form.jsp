<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<c:set var="titulo" value="Nova solicitação"/>
<c:set var="menu" value="nova"/>
<%@ include file="/WEB-INF/views/inc/topo.jspf" %>

<div class="card shadow-sm" style="max-width: 900px">
    <div class="card-header bg-white">
        <h4 class="mb-0"><span class="material-symbols-outlined">add_circle</span> Solicitar coleta de lixo eletrônico</h4>
    </div>
    <div class="card-body">
        <form method="post" action="${ctx}/cidadao/solicitacoes">
            <input type="hidden" name="acao" value="salvar">

            <fieldset class="bloco">
                <legend>Quando</legend>
                <div class="row g-3">
                    <div class="col-md-6"><label class="form-label">Data desejada (a partir de amanhã):</label>
                        <input type="date" class="form-control" name="dataAgendada" value="${obj.dataAgendada}" required></div>
                    <div class="col-md-6"><label class="form-label">Turno:</label>
                        <select class="form-select" name="turnoPreferido" required>
                            <c:forEach items="${opcoes.turnos}" var="op"><option value="${op.key}" ${obj.turnoPreferido == op.key ? 'selected' : ''}>${op.value}</option></c:forEach>
                        </select></div>
                </div>
            </fieldset>

            <fieldset class="bloco">
                <legend>Onde</legend>
                <div class="row g-3">
                    <div class="col-md-3"><label class="form-label">CEP:</label>
                        <input class="form-control" name="cep" value="${fn:escapeXml(obj.cep)}"></div>
                    <div class="col-md-6"><label class="form-label">Rua:</label>
                        <input class="form-control" name="logradouro" value="${fn:escapeXml(obj.logradouro)}" required></div>
                    <div class="col-md-3"><label class="form-label">Número:</label>
                        <input class="form-control" name="numero" value="${fn:escapeXml(obj.numero)}"></div>
                    <div class="col-md-6"><label class="form-label">Bairro:</label>
                        <select class="form-select" name="bairroId" required>
                            <option value="">Selecione o bairro...</option>
                            <c:forEach items="${bairros}" var="b"><option value="${b.id}" ${obj.bairroId == b.id ? 'selected' : ''}><c:out value="${b.nome}"/></option></c:forEach>
                        </select></div>
                </div>
            </fieldset>

            <fieldset class="bloco">
                <legend>O quê</legend>
                <div class="row g-3">
                    <div class="col-md-9"><label class="form-label">Itens para descarte:</label>
                        <textarea class="form-control" name="descricaoItens" rows="2" placeholder="Ex.: 1 monitor, 2 celulares, cabos" required><c:out value="${obj.descricaoItens}"/></textarea></div>
                    <div class="col-md-3"><label class="form-label">Peso estimado (kg):</label>
                        <input class="form-control" name="pesoEstimadoKg" value="${obj.pesoEstimadoKg}"></div>
                    <div class="col-12"><label class="form-label">Observação:</label>
                        <input class="form-control" name="observacao" value="${fn:escapeXml(obj.observacao)}" placeholder="Ponto de referência, portaria etc."></div>
                </div>
            </fieldset>

            <div class="d-flex justify-content-end gap-2">
                <a href="${ctx}/cidadao/solicitacoes" class="btn btn-light border">Cancelar</a>
                <button type="reset" class="btn btn-light border">Limpar</button>
                <button type="submit" class="btn btn-primary">Enviar solicitação</button>
            </div>
        </form>
    </div>
</div>

<%@ include file="/WEB-INF/views/inc/rodape.jspf" %>
