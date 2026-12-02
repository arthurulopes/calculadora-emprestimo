package br.edu.biblioteca;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class MultaTest {

    @ParameterizedTest(name = "{0} dias -> isento")
    @ValueSource(ints = {0, 1, 2, 3})
    void multa_deveSerZero_naFaixaDeTolerancia(int dias) {
        // Arrange
        CalculadoraEmprestimo calc = new CalculadoraEmprestimo();

        // Act
        BigDecimal multa = calc.calcularMulta(dias, Perfil.GRADUACAO);

        // Assert
        assertEquals(new BigDecimal("0.00"), multa);
    }

    @ParameterizedTest(name = "{0} dias -> R$ {1}")
    @CsvSource({"4,10.00", "5,12.50", "9,22.50", "10,25.00"})
    void multa_deveCobrar2e50PorDia_entre4e10Dias(int dias, String esperado) {
        // Arrange
        CalculadoraEmprestimo calc = new CalculadoraEmprestimo();

        // Act
        BigDecimal multa = calc.calcularMulta(dias, Perfil.POS_GRADUACAO);

        // Assert
        assertEquals(new BigDecimal(esperado), multa);
    }

    @ParameterizedTest(name = "{0} dias -> excecao")
    @ValueSource(ints = {-1, -100, Integer.MIN_VALUE})
    void multa_deveLancarExcecao_quandoDiasNegativos(int dias) {
        // Arrange
        CalculadoraEmprestimo calc = new CalculadoraEmprestimo();

        // Act + Assert
        assertThrows(IllegalArgumentException.class, () -> calc.calcularMulta(dias, Perfil.GRADUACAO));
    }

    @Test
    void multa_deveLancarExcecao_quandoPerfilNulo() {
        // Arrange
        CalculadoraEmprestimo calc = new CalculadoraEmprestimo();

        // Act + Assert
        assertThrows(IllegalArgumentException.class, () -> calc.calcularMulta(5, null));
    }
}