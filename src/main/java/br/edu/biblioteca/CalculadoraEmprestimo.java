package br.edu.biblioteca;

import java.math.BigDecimal;

/**
 * Regras de elegibilidade de emprestimo e calculo de multa por atraso.
 */
public class CalculadoraEmprestimo {

    static final int DIAS_TOLERANCIA = 3;
    static final int DIAS_FAIXA_BAIXA = 10;
    static final BigDecimal VALOR_DIA_FAIXA_BAIXA = new BigDecimal("2.50");
    static final BigDecimal VALOR_DIA_EXCEDENTE = new BigDecimal("5.00");
    static final BigDecimal MULTA_MAXIMA = new BigDecimal("150.00");
    private static final int ESCALA = 2;

    /**
     * Valida um novo emprestimo.
     *
     * @return prazo de devolucao em dias
     * @throws IllegalArgumentException perfil nulo, livros atuais &lt; 0 ou solicitados &lt;= 0
     * @throws RegraNegocioException    pendencia financeira/atraso ou limite excedido
     */
    public int validarEmprestimo(Perfil perfil, int livrosAtuais, int livrosSolicitados,
                                 boolean possuiPendencias) {
        validarEntradasEmprestimo(perfil, livrosAtuais, livrosSolicitados);

        if (possuiPendencias) {
            throw new RegraNegocioException("Emprestimo recusado: usuario com pendencias.");
        }

        long total = (long) livrosAtuais + livrosSolicitados;
        if (total > perfil.getLimiteLivros()) {
            throw new RegraNegocioException(
                    "Emprestimo recusado: limite de " + perfil.getLimiteLivros() + " livros excedido.");
        }
        return perfil.getPrazoDias();
    }

    /**
     * Calcula a multa por atraso.
     *
     * @throws IllegalArgumentException dias &lt; 0 ou perfil nulo
     */
    public BigDecimal calcularMulta(int diasAtraso, Perfil perfil) {
        if (perfil == null) {
            throw new IllegalArgumentException("Perfil nao pode ser nulo.");
        }
        if (diasAtraso < 0) {
            throw new IllegalArgumentException("Dias de atraso nao pode ser negativo.");
        }
        if (diasAtraso <= DIAS_TOLERANCIA) {
            return BigDecimal.ZERO.setScale(ESCALA);
        }

        BigDecimal multa;
        if (diasAtraso <= DIAS_FAIXA_BAIXA) {
            multa = VALOR_DIA_FAIXA_BAIXA.multiply(BigDecimal.valueOf(diasAtraso));
        } else {
            BigDecimal faixaBaixa = VALOR_DIA_FAIXA_BAIXA.multiply(BigDecimal.valueOf(DIAS_FAIXA_BAIXA));
            BigDecimal excedente = VALOR_DIA_EXCEDENTE
                    .multiply(BigDecimal.valueOf((long) diasAtraso - DIAS_FAIXA_BAIXA));
            multa = faixaBaixa.add(excedente);
        }
        return multa.min(MULTA_MAXIMA).setScale(ESCALA);
    }

    private void validarEntradasEmprestimo(Perfil perfil, int livrosAtuais, int livrosSolicitados) {
        if (perfil == null) {
            throw new IllegalArgumentException("Perfil nao pode ser nulo.");
        }
        if (livrosAtuais < 0) {
            throw new IllegalArgumentException("Livros atuais nao pode ser negativo.");
        }
        if (livrosSolicitados <= 0) {
            throw new IllegalArgumentException("Livros solicitados deve ser maior que zero.");
        }
    }
}