# RecycleTech

Aplicação web Java (Servlets + JSP + JDBC) com MySQL e Bootstrap.

| Item | Tecnologia |
|---|---|
| IDE | NetBeans (projeto Maven: *File → Open Project*) |
| Linguagem | Java 17 |
| Servidor | Apache Tomcat 10.1 (Jakarta EE 10) |
| Banco | MySQL 8 |
| Front | JSP + JSTL + Bootstrap 5 |

## Como rodar

1. **Banco**: `mysql -u root -p < database/recycletech.sql`
   (cria o banco `recycletech`, as 13 tabelas e os dados de exemplo).
2. **Conexão**: ajuste usuário e senha em `src/main/resources/db.properties`
   (ou defina as variáveis de ambiente `DB_URL`, `DB_USER` e `DB_PASSWORD`).
3. **NetBeans**: abra a pasta `RecycleTech`, cadastre o Tomcat 10.1 em *Tools → Servers*
   e clique em *Run*. Acesse `http://localhost:8080/RecycleTech/`.

### Usuários de teste

| Perfil | E-mail | Senha |
|---|---|---|
| Administrador | admin@recycletech.com | admin123 |
| Operador | operador@recycletech.com | operador123 |
| Cidadão | maria.souza@gmail.com | maria123 |

## Banco de dados (13 tabelas, todas com 10 campos ou mais)

| Tabela | Campos | Descrição |
|---|---|---|
| usuario | 10 | login, senha (hash PBKDF2), perfil (admin/operador/cidadao), ativo |
| funcionario | 12 | nome, CPF, telefone, cargo → ligado a `usuario` |
| bairro | 11 | nome, região, cidade, faixa de CEP |
| ponto_coleta | 14 | ecoponto: endereço, horário, dias, coordenadas → `bairro` |
| material | 11 | papel, plástico, metal, eletrônico, entulho…, unidade de medida |
| ponto_material | 10 | materiais aceitos por ponto (`ponto_coleta` × `material`) |
| veiculo | 12 | placa, modelo, capacidade em kg |
| rota | 12 | dia da semana, turno, `veiculo`, motorista (`funcionario`) |
| rota_bairro | 10 | bairros de cada rota, em ordem (`rota` × `bairro`) |
| solicitante | 15 | cidadão (PF) ou empresa (PJ) → `bairro`, `usuario` |
| agendamento | 16 | código de rastreio, data, status, `solicitante`, `rota` |
| coleta | 12 | coleta realizada, código do certificado → `agendamento`/`rota`, `funcionario` |
| item_coleta | 10 | o que foi recolhido (`coleta` × `material` × peso em kg) |

### Versão simples (4 tabelas)

`database/recycletech_simples.sql` cria o banco `recycletech_simples`, uma versão mínima
para estudo e testes: `usuario`, `ponto_coleta`, `material` e `descarte`
(quem descartou, o quê, onde, quando, peso e status), com dados de exemplo.
Não substitui o banco completo usado pelo backend Java.

```
mysql -u root -p < database/recycletech_simples.sql
```

## Arquitetura (MVC)

```
src/main/java/br/com/recycletech/
├── model/        POJOs das 13 tabelas + Opcoes (valores dos ENUMs)
├── dao/          JDBC com PreparedStatement (BaseDAO + 1 DAO por tabela + DashboardDAO)
├── service/      regras que exigem transação (CadastroService, ColetaService)
├── controller/   Servlets (login, cadastro, logout, base CRUD)
│   ├── admin/    área do administrador/operador
│   └── cidadao/  área do cidadão
├── filter/       AuthFilter (login + perfil) e EncodingFilter (UTF-8)
└── util/         Conexao, SenhaUtil (PBKDF2), Validador (CPF/CNPJ), CodigoUtil
```

### Regras de negócio
- Cadastro de cidadão cria `usuario` + `solicitante` numa única transação; valida CPF, e-mail e senha (mín. 8).
- Login bloqueado após 5 tentativas erradas (o admin desbloqueia ao salvar o usuário).
- Solicitação do cidadão gera **código de rastreio** (`RTxxxxxxxx`) com status `pendente`.
- Operador confirma (`agendado`, exige rota) ou cancela; o cidadão pode cancelar enquanto não concluído.
- Registrar a **coleta** com itens: grava tudo em transação, soma o peso, marca o agendamento como
  `concluido` e emite o **certificado** (`CERTaaaaXXXX`).

## Rotas e telas (contrato para as JSPs em `WEB-INF/views/`)

| URL | Perfil | View | Atributos |
|---|---|---|---|
| `/login` | público | `login.jsp` | `erro`, `sucesso`, `email` |
| `/cadastro` | público | `cadastro.jsp` | `obj`, `bairros`, `erro` |
| `/logout` | logado | — | — |
| `/cidadao/dashboard` | cidadão | `cidadao/dashboard.jsp` | `resumo`, `solicitacoes` |
| `/cidadao/solicitacoes` | cidadão | `cidadao/solicitacoes.jsp` / `solicitacao-form.jsp` (`?acao=nova`) | `lista` / `obj`, `bairros` |
| `/cidadao/certificados` | cidadão | `cidadao/certificados.jsp` / `certificado.jsp` (`?codigo=`) | `lista` / `coleta`, `agendamento` |
| `/cidadao/rastrear` | cidadão | `cidadao/rastrear.jsp` | `codigo`, `agendamento`, `coleta` |
| `/admin/dashboard` | admin, operador | `admin/dashboard.jsp` | `resumo`, `pesoPorCategoria`, `pendentes` |
| `/admin/{cadastro}` | admin, operador* | `admin/{cadastro}/lista.jsp` e `form.jsp` | `lista` / `obj` + selects |

`{cadastro}` = `usuarios`*, `funcionarios`*, `bairros`, `materiais`, `veiculos`, `solicitantes`,
`pontos`, `rotas`, `agendamentos`, `coletas` (*somente admin).
Ações: `GET ?acao=novo|editar&id=`, `POST acao=salvar|excluir`. Extras:
`pontos?acao=materiais`, `rotas?acao=bairros`, `coletas?acao=ver`, `agendamentos` `POST acao=status`.

Mensagens: `${sucesso}` e `${erro}`. Opções dos selects: `${opcoes.turnos}`, `${opcoes.cargos}` etc.
