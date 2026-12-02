package br.edu.biblioteca;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class EmprestimoTest {

    @ParameterizedTest(name = "{0}: {1} atuais + {2} solicitados -> {3} dias")
    @CsvSource({
        "GRADUACAO,0,1,15", "GRADUACAO,2,1,15", "GRADUACAO,0,3,15",
        "POS_GRADUACAO,0,1,30", "POS_GRADUACAO,4,1,30", "POS_GRADUACAO,0,5,30",
        "PROFESSOR,0,1,45", "PROFESSOR,9,1,45", "PROFESSOR,0,10,45"
    })
    void emprestimo_deveRetornarPrazo_quandoDentroDoLimite(Perfil perfil, int atuais, int solicitados,
                                                           int prazoEsperado) {
        // Arrange
        CalculadoraEmprestimo calc = new CalculadoraEmprestimo();

        // Act
        int prazo = calc.validarEmprestimo(perfil, atuais, solicitados, false);

        // Assert
        assertEquals(prazoEsperado, prazo);
    }

    @ParameterizedTest(name = "{0}: {1} atuais + {2} solicitados -> recusa")
    @CsvSource({
        "GRADUACAO,3,1", "GRADUACAO,2,2", "GRADUACAO,0,4",
        "POS_GRADUACAO,5,1", "POS_GRADUACAO,0,6",
        "PROFESSOR,10,1", "PROFESSOR,0,11"
    })
    void emprestimo_deveLancarRegraNegocio_quandoExcedeLimite(Perfil perfil, int atuais, int solicitados) {
        // Arrange
        CalculadoraEmprestimo calc = new CalculadoraEmprestimo();

        // Act
        RegraNegocioException ex = assertThrows(RegraNegocioException.class,
                () -> calc.validarEmprestimo(perfil, atuais, solicitados, false));

        // Assert
        assertTrue(ex.getMessage().contains("limite"));
    }

    @Test
    void emprestimo_deveLancarRegraNegocio_quandoSomaExcedeIntMax() {
        // Arrange
        CalculadoraEmprestimo calc = new CalculadoraEmprestimo();

        // Act + Assert
        assertThrows(RegraNegocioException.class,
                () -> calc.validarEmprestimo(Perfil.PROFESSOR, Integer.MAX_VALUE, 1, false));
    }
}