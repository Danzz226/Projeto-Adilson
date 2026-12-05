<%@ include file="/WEB-INF/views/inc/taglibs.jspf" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>RecycleTech - Entrar</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Material+Symbols+Outlined:opsz,wght,FILL,GRAD@20..48,100..700,0..1,-50..200">
    <link rel="stylesheet" href="${ctx}/css/app.css">
</head>
<body>
<div class="cartao-login card shadow-sm">
    <div class="card-body p-4">
        <div class="text-center mb-4">
            <span class="material-symbols-outlined logo" style="font-size:56px">recycling</span>
            <h3 class="text-primary">RecycleTech</h3>
            <p class="text-muted mb-0">Descarte correto de lixo eletrônico</p>
        </div>

        <c:if test="${not empty sucesso}"><div class="alert alert-success"><c:out value="${sucesso}"/></div></c:if>
        <c:if test="${not empty erro}"><div class="alert alert-danger"><c:out value="${erro}"/></div></c:if>

        <form method="post" action="${ctx}/login">
            <div class="mb-3">
                <label class="form-label" for="email">E-mail:</label>
                <input type="email" class="form-control" id="email" name="email" value="${fn:escapeXml(email)}" required autofocus>
            </div>
            <div class="mb-3">
                <label class="form-label" for="senha">Senha:</label>
                <input type="password" class="form-control" id="senha" name="senha" required>
            </div>
            <button type="submit" class="btn btn-primary w-100">
                <span class="material-symbols-outlined">login</span> Entrar
            </button>
        </form>
        <hr>
        <p class="text-center mb-0">Ainda não tem conta? <a href="${ctx}/cadastro">Criar conta de cidadão</a></p>
    </div>
</div>
</body>
</html>
