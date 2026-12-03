package br.com.recycletech.model;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Valores das colunas ENUM do banco e seus rótulos.
 * Usados na validação (servlets) e nos &lt;select&gt; das JSPs
 * (publicados no escopo de aplicação pelo AppListener, ex.: ${opcoes.turnos}).
 */
public final class Opcoes {

    private Opcoes() {
    }

    public static final Map<String, String> PERFIS = mapa("admin", "Administrador", "operador", "Operador", "cidadao", "Cidadão");
    public static final Map<String, String> CARGOS = mapa("motorista", "Motorista", "coletor", "Coletor",
            "operador", "Operador", "supervisor", "Supervisor", "administrativo", "Administrativo");
    public static final Map<String, String> REGIOES = mapa("Centro", "Centro", "Norte", "Norte", "Sul", "Sul",
            "Leste", "Leste", "Oeste", "Oeste");
    public static final Map<String, String> CATEGORIAS = mapa("papel", "Papel", "plastico", "Plástico", "metal", "Metal",
            "vidro", "Vidro", "eletronico", "Eletrônico", "entulho", "Entulho", "organico", "Orgânico", "outro", "Outro");
    public static final Map<String, String> UNIDADES = mapa("kg", "Quilograma (kg)", "un", "Unidade (un)",
            "l", "Litro (l)", "m3", "Metro cúbico (m³)");
    public static final Map<String, String> TIPOS_VEICULO = mapa("caminhao", "Caminhão", "van", "Van",
            "utilitario", "Utilitário", "carro", "Carro");
    public static final Map<String, String> DIAS_SEMANA = mapa("segunda", "Segunda-feira", "terca", "Terça-feira",
            "quarta", "Quarta-feira", "quinta", "Quinta-feira", "sexta", "Sexta-feira", "sabado", "Sábado", "domingo", "Domingo");
    public static final Map<String, String> TURNOS = mapa("manha", "Manhã", "tarde", "Tarde", "noite", "Noite");
    public static final Map<String, String> TIPOS_SOLICITANTE = mapa("PF", "Pessoa física", "PJ", "Pessoa jurídica");
    public static final Map<String, String> STATUS_AGENDAMENTO = mapa("pendente", "Pendente", "agendado", "Agendado",
            "concluido", "Concluído", "cancelado", "Cancelado");
    public static final Map<String, String> CONDICOES = mapa("funcionando", "Funcionando", "defeito", "Com defeito",
            "sucata", "Sucata");
    public static final Map<String, String> DESTINOS = mapa("reciclagem", "Reciclagem", "reuso", "Reuso",
            "descontaminacao", "Descontaminação", "aterro", "Aterro");

    /** Chaves de um mapa como array, para Form.opcao(...). */
    public static String[] chaves(Map<String, String> m) {
        return m.keySet().toArray(String[]::new);
    }

    /** Todos os mapas, para o escopo de aplicação. */
    public static Map<String, Map<String, String>> todas() {
        Map<String, Map<String, String>> m = new LinkedHashMap<>();
        m.put("perfis", PERFIS);
        m.put("cargos", CARGOS);
        m.put("regioes", REGIOES);
        m.put("categorias", CATEGORIAS);
        m.put("unidades", UNIDADES);
        m.put("tiposVeiculo", TIPOS_VEICULO);
        m.put("diasSemana", DIAS_SEMANA);
        m.put("turnos", TURNOS);
        m.put("tiposSolicitante", TIPOS_SOLICITANTE);
        m.put("statusAgendamento", STATUS_AGENDAMENTO);
        m.put("condicoes", CONDICOES);
        m.put("destinos", DESTINOS);
        return m;
    }

    private static Map<String, String> mapa(String... kv) {
        Map<String, String> m = new LinkedHashMap<>();
        for (int i = 0; i < kv.length; i += 2) {
            m.put(kv[i], kv[i + 1]);
        }
        return java.util.Collections.unmodifiableMap(m);
    }
}
