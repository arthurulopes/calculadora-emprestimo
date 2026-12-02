package br.edu.biblioteca;

import java.math.BigDecimal;

public class CalculadoraEmprestimo {

    public BigDecimal calcularMulta(int diasAtraso, Perfil perfil) {
        if (perfil == null) {
            throw new IllegalArgumentException("Perfil nao pode ser nulo.");
        }
        if (diasAtraso < 0) {
            throw new IllegalArgumentException("Dias de atraso nao pode ser negativo.");
        }
        if (diasAtraso <= 3) {
            return BigDecimal.ZERO.setScale(2);
        }
        return new BigDecimal("2.50").multiply(BigDecimal.valueOf(diasAtraso)).setScale(2);
    }
}