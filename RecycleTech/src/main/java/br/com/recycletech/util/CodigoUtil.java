package br.com.recycletech.util;

import java.security.SecureRandom;
import java.time.Year;

/** Geração de códigos de rastreio e de certificado. */
public final class CodigoUtil {

    private static final String ALFABETO = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789"; // sem 0/O/1/I
    private static final SecureRandom RANDOM = new SecureRandom();

    private CodigoUtil() {
    }

    private static String aleatorio(int tamanho) {
        StringBuilder sb = new StringBuilder(tamanho);
        for (int i = 0; i < tamanho; i++) {
            sb.append(ALFABETO.charAt(RANDOM.nextInt(ALFABETO.length())));
        }
        return sb.toString();
    }

    /** Ex.: RT7K2M9Q4A (10 caracteres). */
    public static String codigoRastreio() {
        return "RT" + aleatorio(8);
    }

    /** Ex.: CERT2026X7Q9 (12 caracteres). */
    public static String codigoCertificado() {
        return "CERT" + Year.now().getValue() + aleatorio(4);
    }
}
