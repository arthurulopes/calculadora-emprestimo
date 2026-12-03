package br.edu.biblioteca;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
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

    @ParameterizedTest(name = "{0} dias -> R$ {1}")
    @CsvSource({"11,30.00", "12,35.00", "20,75.00", "34,145.00"})
    void multa_deveCobrar5PorDiaExcedente_acimaDe10Dias(int dias, String esperado) {
        // Arrange
        CalculadoraEmprestimo calc = new CalculadoraEmprestimo();

        // Act
        BigDecimal multa = calc.calcularMulta(dias, Perfil.PROFESSOR);

        // Assert
        assertEquals(new BigDecimal(esperado), multa);
    }

    @ParameterizedTest(name = "{0} dias -> teto")
    @ValueSource(ints = {35, 36, 100, 1000, Integer.MAX_VALUE})
    void multa_deveSerLimitadaAoTeto_apartirDe35Dias(int dias) {
        // Arrange
        CalculadoraEmprestimo calc = new CalculadoraEmprestimo();

        // Act
        BigDecimal multa = calc.calcularMulta(dias, Perfil.GRADUACAO);

        // Assert
        assertEquals(new BigDecimal("150.00"), multa);
    }

    @ParameterizedTest
    @EnumSource(Perfil.class)
    void multa_deveSerIgualParaTodosOsPerfis(Perfil perfil) {
        // Arrange
        CalculadoraEmprestimo calc = new CalculadoraEmprestimo();

        // Act
        BigDecimal multa = calc.calcularMulta(11, perfil);

        // Assert
        assertEquals(new BigDecimal("30.00"), multa);
    }

    @ParameterizedTest(name = "{0} dias -> excecao")
    @ValueSource(ints = {-1, -100, Integer.MIN_VALUE})
    void multa_deveLancarExcecao_quandoDiasNegativos(int dias) {
        // Arrange
        CalculadoraEmprestimo calc = new CalculadoraEmprestimo();

        // Act
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> calc.calcularMulta(dias, Perfil.GRADUACAO));

        // Assert
        assertTrue(ex.getMessage().contains("negativo"));
    }

    @Test
    void multa_deveLancarExcecao_quandoPerfilNulo() {
        // Arrange
        CalculadoraEmprestimo calc = new CalculadoraEmprestimo();

        // Act
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> calc.calcularMulta(5, null));

        // Assert
        assertTrue(ex.getMessage().contains("Perfil"));
    }
}