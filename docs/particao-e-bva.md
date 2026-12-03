# Partição de Equivalência e Análise do Valor Limite

## Premissas
- RF01 retorna o prazo (15/30/45) quando aprovado.
- Livros atuais < 0 ou solicitados <= 0: `IllegalArgumentException`.
- Ordem: entradas inválidas > pendência > limite.
- `atuais + solicitados <= limite` aprova.
- Perfil é `enum`: só existe a classe inválida `null` (sem "desconhecido").
- Perfil não altera o valor da multa; `null` lança exceção.

## RF02 - Multa (dias)
| Classe | Faixa | Tipo | Esperado | Valores limite (testes) |
|---|---|---|---|---|
| I1 | < 0 | Inválida | IllegalArgumentException | -1, MIN_VALUE |
| V1 | 0–3 | Válida | R$ 0,00 | 0, 1, 3 |
| V2 | 4–10 | Válida | 2,50 × dias | 4 (10,00), 10 (25,00) |
| V3 | 11–34 | Válida | 25 + 5 × (dias−10) | 11 (30,00), 34 (145,00) |
| V4 | ≥ 35 | Válida (teto) | R$ 150,00 | 35, 36, 1000, MAX_VALUE |
| I2 | perfil null | Inválida | IllegalArgumentException | null |

## RF01 - Limites
| Perfil | Limite | Prazo | Aprova (soma = limite) | Recusa (soma = limite+1) |
|---|---|---|---|---|
| GRADUACAO | 3 | 15 | 0+3, 2+1 | 3+1, 2+2 |
| POS_GRADUACAO | 5 | 30 | 0+5, 4+1 | 5+1 |
| PROFESSOR | 10 | 45 | 0+10, 9+1 | 10+1 |

## RF01 - Classes inválidas e de regra
| Classe | Condição | Resultado |
|---|---|---|
| I1 | perfil null | IllegalArgumentException |
| I3 | atuais < 0 (borda −1) | IllegalArgumentException |
| I4 | solicitados <= 0 (bordas 0, −1) | IllegalArgumentException |
| R1 | pendência = true | RegraNegocioException |
| R2 | soma > limite | RegraNegocioException |
| Precedência | inválido + pendência | IllegalArgumentException |
| Precedência | pendência + excede limite | RegraNegocioException (pendência) |
