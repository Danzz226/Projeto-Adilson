package br.com.recycletech.controller;

import br.com.recycletech.util.ValidacaoException;
import jakarta.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Leitura e conversão dos parâmetros de formulário.
 * Os erros são acumulados (não interrompem a leitura), para que o formulário
 * volte preenchido com todos os valores válidos. Chame validar() ao final.
 */
public class Form {

    private final HttpServletRequest req;
    private final List<String> erros = new ArrayList<>();

    public Form(HttpServletRequest req) {
        this.req = req;
    }

    public void erro(String mensagem) {
        erros.add(mensagem);
    }

    public boolean temErros() {
        return !erros.isEmpty();
    }

    /** Lança ValidacaoException com todas as mensagens acumuladas. */
    public void validar() throws ValidacaoException {
        if (temErros()) {
            throw new ValidacaoException(String.join(" ", erros));
        }
    }

    /** Texto aparado; null se vazio. */
    public String str(String nome) {
        String v = req.getParameter(nome);
        if (v == null) {
            return null;
        }
        v = v.trim();
        return v.isEmpty() ? null : v;
    }

    public String obrigatorio(String nome, String rotulo) {
        String v = str(nome);
        if (v == null) {
            erro("O campo \"" + rotulo + "\" é obrigatório.");
        }
        return v;
    }

    public Integer inteiro(String nome, String rotulo) {
        String v = str(nome);
        try {
            return v == null ? null : Integer.valueOf(v);
        } catch (NumberFormatException e) {
            erro("Número inteiro inválido em \"" + rotulo + "\".");
            return null;
        }
    }

    public Integer inteiroObrigatorio(String nome, String rotulo) {
        if (str(nome) == null) {
            erro("O campo \"" + rotulo + "\" é obrigatório.");
            return null;
        }
        return inteiro(nome, rotulo);
    }

    public BigDecimal decimal(String nome, String rotulo) {
        return decimalDe(str(nome), rotulo);
    }

    public BigDecimal decimalObrigatorio(String nome, String rotulo) {
        if (str(nome) == null) {
            erro("O campo \"" + rotulo + "\" é obrigatório.");
            return null;
        }
        return decimal(nome, rotulo);
    }

    /** Aceita "1.234,56" e "1234.56". */
    public BigDecimal decimalDe(String v, String rotulo) {
        if (v == null || v.isBlank()) {
            return null;
        }
        String n = v.trim();
        if (n.contains(",")) {
            n = n.replace(".", "").replace(",", ".");
        }
        try {
            return new BigDecimal(n);
        } catch (NumberFormatException e) {
            erro("Valor numérico inválido em \"" + rotulo + "\".");
            return null;
        }
    }

    /** input type="date" (yyyy-MM-dd). */
    public LocalDate data(String nome, String rotulo) {
        String v = str(nome);
        try {
            return v == null ? null : LocalDate.parse(v);
        } catch (DateTimeParseException e) {
            erro("Data inválida em \"" + rotulo + "\".");
            return null;
        }
    }

    public LocalDate dataObrigatoria(String nome, String rotulo) {
        if (str(nome) == null) {
            erro("O campo \"" + rotulo + "\" é obrigatório.");
            return null;
        }
        return data(nome, rotulo);
    }

    /** input type="time" (HH:mm). */
    public LocalTime hora(String nome, String rotulo) {
        String v = str(nome);
        try {
            return v == null ? null : LocalTime.parse(v);
        } catch (DateTimeParseException e) {
            erro("Horário inválido em \"" + rotulo + "\".");
            return null;
        }
    }

    public LocalTime horaObrigatoria(String nome, String rotulo) {
        if (str(nome) == null) {
            erro("O campo \"" + rotulo + "\" é obrigatório.");
            return null;
        }
        return hora(nome, rotulo);
    }

    /** Checkbox: marcado = true. */
    public boolean bool(String nome) {
        String v = req.getParameter(nome);
        return v != null && (v.equals("on") || v.equals("true") || v.equals("1"));
    }

    /** Garante que o valor está entre as opções permitidas (colunas ENUM). */
    public String opcao(String nome, String rotulo, String... permitidos) {
        String v = obrigatorio(nome, rotulo);
        if (v != null && !Arrays.asList(permitidos).contains(v)) {
            erro("Opção inválida em \"" + rotulo + "\".");
            return null;
        }
        return v;
    }

    public String[] lista(String nome) {
        String[] v = req.getParameterValues(nome);
        return v == null ? new String[0] : v;
    }
}
