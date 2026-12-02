package br.edu.biblioteca;

/** Lancada quando uma regra de negocio impede a operacao (pendencia ou limite excedido). */
public class RegraNegocioException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public RegraNegocioException(String mensagem) {
        super(mensagem);
    }
}
