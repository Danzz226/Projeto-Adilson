<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>RecycleTech - Criar conta</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Material+Symbols+Outlined:opsz,wght,FILL,GRAD@20..48,100..700,0..1,-50..200">
    <link rel="stylesheet" href="${ctx}/css/app.css">
</head>
<body>
<div class="container my-5" style="max-width: 760px">
    <div class="card shadow-sm">
        <div class="card-header bg-white">
            <h4 class="mb-0"><span class="material-symbols-outlined">person_add</span> Criar conta de cidadão</h4>
        </div>
        <div class="card-body">
            <c:if test="${not empty erro}"><div class="alert alert-danger"><c:out value="${erro}"/></div></c:if>

            <form method="post" action="${ctx}/cadastro">
                <fieldset class="bloco">
                    <legend>Dados pessoais</legend>
                    <div class="row g-3">
                        <div class="col-md-8"><label class="form-label">Nome completo:</label>
                            <input class="form-control" name="nome" value="${fn:escapeXml(obj.nome)}" required></div>
                        <div class="col-md-4"><label class="form-label">CPF:</label>
                            <input class="form-control" name="cpf" value="${fn:escapeXml(obj.cpfCnpj)}" placeholder="000.000.000-00" required></div>
                        <div class="col-md-6"><label class="form-label">E-mail:</label>
                            <input type="email" class="form-control" name="email" value="${fn:escapeXml(obj.email)}" required></div>
                        <div class="col-md-6"><label class="form-label">Telefone:</label>
                            <input class="form-control" name="telefone" value="${fn:escapeXml(obj.telefone)}"></div>
                    </div>
                </fieldset>

                <fieldset class="bloco">
                    <legend>Endereço</legend>
                    <div class="row g-3">
                        <div class="col-md-4"><label class="form-label">CEP:</label>
                            <input class="form-control" name="cep" value="${fn:escapeXml(obj.cep)}"></div>
                        <div class="col-md-4"><label class="form-label">Cidade:</label>
                            <input class="form-control" name="cidade" value="${fn:escapeXml(empty obj.cidade ? 'Mogi das Cruzes' : obj.cidade)}" required></div>
                        <div class="col-md-4"><label class="form-label">Bairro:</label>
                            <select class="form-select" name="bairroId">
                                <option value="">Selecione...</option>
                                <c:forEach items="${bairros}" var="b">
                                    <option value="${b.id}" ${obj.bairroId == b.id ? 'selected' : ''}><c:out value="${b.nome}"/></option>
                                </c:forEach>
                            </select></div>
                        <div class="col-md-6"><label class="form-label">Rua:</label>
                            <input class="form-control" name="logradouro" value="${fn:escapeXml(obj.logradouro)}" required></div>
                        <div class="col-md-2"><label class="form-label">Número:</label>
                            <input class="form-control" name="numero" value="${fn:escapeXml(obj.numero)}" required></div>
                        <div class="col-md-4"><label class="form-label">Complemento:</label>
                            <input class="form-control" name="complemento" value="${fn:escapeXml(obj.complemento)}"></div>
                    </div>
                </fieldset>

                <fieldset class="bloco">
                    <legend>Acesso</legend>
                    <div class="row g-3">
                        <div class="col-md-6"><label class="form-label">Senha (mínimo 8 caracteres):</label>
                            <input type="password" class="form-control" name="senha" minlength="8" required></div>
                        <div class="col-md-6"><label class="form-label">Confirmar senha:</label>
                            <input type="password" class="form-control" name="confirmarSenha" minlength="8" required></div>
                    </div>
                </fieldset>

                <div class="d-flex justify-content-end gap-2">
                    <a href="${ctx}/login" class="btn btn-light border">Voltar</a>
                    <button type="reset" class="btn btn-light border">Limpar</button>
                    <button type="submit" class="btn btn-primary"><span class="material-symbols-outlined">save</span> Criar conta</button>
                </div>
            </form>
        </div>
    </div>
</div>
</body>
</html>
