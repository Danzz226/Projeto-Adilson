package br.com.recycletech.util;

/** Erro de validação de formulário, com mensagem para o usuário. */
public class ValidacaoException extends Exception {

    public ValidacaoException(String mensagem) {
        super(mensagem);
    }
}
