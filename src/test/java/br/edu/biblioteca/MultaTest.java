package br.edu.biblioteca;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class MultaTest {

    @ParameterizedTest(name = "{0} dias -> isento")
    @ValueSource(ints = {0, 1, 2, 3})
    void multa_deveSerZero_naFaixaDeTolerancia(int dias) {
        
        CalculadoraEmprestimo calc = new CalculadoraEmprestimo();

        BigDecimal multa = calc.calcularMulta(dias, Perfil.GRADUACAO);

        assertEquals(new BigDecimal("0.00"), multa);
    }
}