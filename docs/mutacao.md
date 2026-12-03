# Análise de Mutação (manual)

Um mutante por vez; após cada execução a alteração foi revertida com `git checkout src/main`.

| # | Local | Original | Mutante | Resultado | Testes que detectaram |
|---|---|---|---|---|---|
| 1 | validarEmprestimo | total > limite | total >= limite | Morto (6 erros) | emprestimo_deveRetornarPrazo_quandoDentroDoLimite (soma igual ao limite) |
| 2 | VALOR_DIA_EXCEDENTE | 5.00 | 4.00 | Morto (9 falhas) | multa_deveCobrar5PorDiaExcedente_acimaDe10Dias, multa_deveSerIgualParaTodosOsPerfis, multa_deveSerLimitadaAoTeto_apartirDe35Dias |
| 3 | MULTA_MAXIMA | 150.00 | 151.00 | Morto | multa_deveSerLimitadaAoTeto_apartirDe35Dias (casos de 36 dias ou mais) |

Nenhum mutante sobreviveu, então não foi necessário ajustar a suíte.