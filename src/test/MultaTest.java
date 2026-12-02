package br.edu.biblioteca;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class MultaTest {

    @ParameterizedTest(name = "{0} dias -> isento")
    @ValueSource(ints = {0, 1, 2, 3})
    void multa_deveSerZero_naFaixaDeTolerancia(int dias) {
        
        CalculadoraEmprestimo calc = new CalculadoraEmprestimo();

        BigDecimal multa = calc.calcularMulta(dias, Perfil.GRADUACAO);

        
        assertEquals(new BigDecimal("0.00"), multa);
    }

    @ParameterizedTest(name = "{0} dias -> R$ {1}")
    @CsvSource({"4,10.00", "5,12.50", "9,22.50", "10,25.00"})
    void multa_deveCobrar2e50PorDia_entre4e10Dias(int dias, String esperado) {
        
        CalculadoraEmprestimo calc = new CalculadoraEmprestimo();

        BigDecimal multa = calc.calcularMulta(dias, Perfil.POS_GRADUACAO);

        assertEquals(new BigDecimal(esperado), multa);
    }

    @ParameterizedTest(name = "{0} dias -> excecao")
    @ValueSource(ints = {-1, -100, Integer.MIN_VALUE})
    void multa_deveLancarExcecao_quandoDiasNegativos(int dias) {
        
        CalculadoraEmprestimo calc = new CalculadoraEmprestimo();

        assertThrows(IllegalArgumentException.class, () -> calc.calcularMulta(dias, Perfil.GRADUACAO));
    }

    @Test
    void multa_deveLancarExcecao_quandoPerfilNulo() {
    
        CalculadoraEmprestimo calc = new CalculadoraEmprestimo();

        assertThrows(IllegalArgumentException.class, () -> calc.calcularMulta(5, null));
    }
}