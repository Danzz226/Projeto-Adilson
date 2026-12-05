<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<c:set var="titulo" value="Lançamento de coleta"/>
<c:set var="menu" value="coletas"/>
<%@ include file="/WEB-INF/views/inc/topo.jspf" %>
<%-- Tela de lançamento (transacional), no modelo da aula 13:
     informações principais + adicionar itens + tabela de itens com total. --%>

<div class="card shadow-sm" style="max-width: 1000px">
    <div class="card-header bg-white">
        <h4 class="mb-0"><span class="material-symbols-outlined">local_shipping</span>
            ${empty obj.id ? 'Lançamento de Coleta' : 'Editar Coleta nº ' += obj.id}</h4>
    </div>
    <div class="card-body">
        <form method="post" action="${ctx}/admin/coletas" id="formColeta">
            <input type="hidden" name="acao" value="salvar">
            <input type="hidden" name="id" value="${obj.id}">

            <fieldset class="bloco">
                <legend>Informações Principais</legend>
                <div class="row g-3">
                    <c:if test="${empty obj.id}">
                        <div class="col-md-6"><label class="form-label">Agendamento:</label>
                            <select class="form-select" name="agendamentoId">
                                <option value="">Coleta avulsa (sem agendamento)</option>
                                <c:forEach items="${agendamentos}" var="a">
                                    <option value="${a.id}" ${obj.agendamentoId == a.id ? 'selected' : ''}><c:out value="${a.codigoRastreio} - ${a.solicitanteNome}"/></option>
                                </c:forEach>
                            </select></div>
                    </c:if>
                    <c:if test="${not empty obj.id}">
                        <input type="hidden" name="agendamentoId" value="${obj.agendamentoId}">
                    </c:if>
                    <div class="col-md-6"><label class="form-label">Rota:</label>
                        <select class="form-select" name="rotaId">
                            <option value="">Selecione uma rota...</option>
                            <c:forEach items="${rotas}" var="r"><option value="${r.id}" ${obj.rotaId == r.id ? 'selected' : ''}><c:out value="${r.nome}"/></option></c:forEach>
                        </select></div>
                    <div class="col-md-6"><label class="form-label">Funcionário responsável:</label>
                        <select class="form-select" name="funcionarioId" required>
                            <option value="">Selecione um funcionário...</option>
                            <c:forEach items="${funcionarios}" var="fu"><option value="${fu.id}" ${obj.funcionarioId == fu.id ? 'selected' : ''}><c:out value="${fu.nome}"/></option></c:forEach>
                        </select></div>
                    <div class="col-md-2"><label class="form-label">Data da coleta:</label>
                        <input type="date" class="form-control" name="dataColeta" value="${obj.dataColeta}" required></div>
                    <div class="col-md-2"><label class="form-label">Início:</label>
                        <input type="time" class="form-control" name="horaInicio" value="<rt:data valor="${obj.horaInicio}"/>"></div>
                    <div class="col-md-2"><label class="form-label">Fim:</label>
                        <input type="time" class="form-control" name="horaFim" value="<rt:data valor="${obj.horaFim}"/>"></div>
                    <div class="col-12"><label class="form-label">Observação:</label>
                        <input class="form-control" name="observacao" value="${fn:escapeXml(obj.observacao)}"></div>
                </div>
            </fieldset>

            <c:choose>
                <c:when test="${empty obj.id}">
                    <fieldset class="bloco">
                        <legend>Adicionar Materiais à Coleta</legend>
                        <div class="row g-2 align-items-end">
                            <div class="col-md-4"><label class="form-label">Material:</label>
                                <select class="form-select" id="selMaterial">
                                    <option value="">Selecione um material...</option>
                                    <c:forEach items="${materiais}" var="m"><option value="${m.id}"><c:out value="${m.nome}"/></option></c:forEach>
                                </select></div>
                            <div class="col-md-2"><label class="form-label">Peso (kg):</label>
                                <input class="form-control" id="txtPeso" placeholder="0,00"></div>
                            <div class="col-md-1"><label class="form-label">Qtd.:</label>
                                <input type="number" class="form-control" id="txtQtd" value="1" min="1"></div>
                            <div class="col-md-2"><label class="form-label">Condição:</label>
                                <select class="form-select" id="selCondicao">
                                    <c:forEach items="${opcoes.condicoes}" var="op"><option value="${op.key}">${op.value}</option></c:forEach>
                                </select></div>
                            <div class="col-md-2"><label class="form-label">Destino:</label>
                                <select class="form-select" id="selDestino">
                                    <c:forEach items="${opcoes.destinos}" var="op"><option value="${op.key}">${op.value}</option></c:forEach>
                                </select></div>
                            <div class="col-md-1"><button type="button" class="btn btn-light border w-100" onclick="adicionarItem()">Adicionar</button></div>
                        </div>
                    </fieldset>

                    <fieldset class="bloco">
                        <legend>Itens da Coleta</legend>
                        <table class="table table-bordered align-middle mb-2">
                            <thead class="table-light"><tr><th>Material</th><th>Qtd.</th><th>Peso (kg)</th><th>Condição</th><th>Destino</th><th>Ação</th></tr></thead>
                            <tbody id="itens">
                            <%-- Itens que voltam preenchidos quando o servidor recusa o formulário --%>
                            <c:forEach items="${obj.itens}" var="it">
                                <tr>
                                    <td><c:forEach items="${materiais}" var="m"><c:if test="${m.id == it.materialId}"><c:out value="${m.nome}"/></c:if></c:forEach>
                                        <input type="hidden" name="itemMaterialId" value="${it.materialId}"></td>
                                    <td>${it.quantidade}<input type="hidden" name="itemQuantidade" value="${it.quantidade}"></td>
                                    <td>${it.pesoKg}<input type="hidden" name="itemPesoKg" value="${it.pesoKg}"></td>
                                    <td>${opcoes.condicoes[it.condicao]}<input type="hidden" name="itemCondicao" value="${it.condicao}"></td>
                                    <td>${opcoes.destinos[it.destino]}<input type="hidden" name="itemDestino" value="${it.destino}"></td>
                                    <td><button type="button" class="btn btn-light border btn-sm" onclick="removerItem(this)">Remover</button></td>
                                </tr>
                            </c:forEach>
                            </tbody>
                        </table>
                        <p class="text-end fs-5 mb-0"><strong>Peso total da coleta: <span id="total">0,00</span> kg</strong></p>
                    </fieldset>
                </c:when>
                <c:otherwise>
                    <div class="alert alert-info">Os itens desta coleta são alterados na tela
                        <a href="${ctx}/admin/coletas?acao=ver&id=${obj.id}">Consultar coleta</a>.</div>
                </c:otherwise>
            </c:choose>

            <hr>
            <div class="d-flex justify-content-end gap-2">
                <a href="${ctx}/admin/coletas" class="btn btn-light border">Cancelar</a>
                <button type="submit" class="btn btn-primary">Salvar Lançamento</button>
            </div>
        </form>
    </div>
</div>

<script>
    // Adiciona uma linha na tabela de itens, com campos ocultos que vão para o servidor
    function adicionarItem() {
        const material = document.getElementById("selMaterial");
        const peso = document.getElementById("txtPeso");
        const qtd = document.getElementById("txtQtd");
        const condicao = document.getElementById("selCondicao");
        const destino = document.getElementById("selDestino");

        const valorPeso = parseFloat(peso.value.replace(",", "."));
        if (material.value === "") {
            alert("Selecione um material.");
            return;
        }
        if (isNaN(valorPeso) || valorPeso <= 0) {
            alert("Informe um peso maior que zero.");
            peso.focus();
            return;
        }

        const linha = document.createElement("tr");
        linha.appendChild(celula(material.options[material.selectedIndex].text, "itemMaterialId", material.value));
        linha.appendChild(celula(qtd.value || "1", "itemQuantidade", qtd.value || "1"));
        linha.appendChild(celula(valorPeso.toFixed(2).replace(".", ","), "itemPesoKg", valorPeso.toFixed(2)));
        linha.appendChild(celula(condicao.options[condicao.selectedIndex].text, "itemCondicao", condicao.value));
        linha.appendChild(celula(destino.options[destino.selectedIndex].text, "itemDestino", destino.value));

        const acao = document.createElement("td");
        acao.innerHTML = '<button type="button" class="btn btn-light border btn-sm" onclick="removerItem(this)">Remover</button>';
        linha.appendChild(acao);
        document.getElementById("itens").appendChild(linha);

        material.value = "";
        peso.value = "";
        qtd.value = "1";
        calcularTotal();
    }

    // Cria uma célula com o texto visível e o campo oculto do formulário
    function celula(texto, nome, valor) {
        const td = document.createElement("td");
        td.textContent = texto;
        const oculto = document.createElement("input");
        oculto.type = "hidden";
        oculto.name = nome;
        oculto.value = valor;
        td.appendChild(oculto);
        return td;
    }

    function removerItem(botao) {
        botao.closest("tr").remove();
        calcularTotal();
    }

    function calcularTotal() {
        let total = 0;
        document.querySelectorAll("input[name='itemPesoKg']").forEach(function (campo) {
            total += parseFloat(campo.value);
        });
        document.getElementById("total").textContent = total.toFixed(2).replace(".", ",");
    }

    // Não deixa salvar um lançamento novo sem itens
    document.getElementById("formColeta").addEventListener("submit", function (e) {
        if (document.getElementById("itens") && document.querySelectorAll("input[name='itemMaterialId']").length === 0) {
            alert("Adicione pelo menos um material à coleta.");
            e.preventDefault();
        }
    });

    if (document.getElementById("total")) {
        calcularTotal();
    }
</script>

<%@ include file="/WEB-INF/views/inc/rodape.jspf" %>
