# Roteiro de teste (Classe Veiculo)

| Nº | Caso | Entrada | Resultado esperado | Resultado obtido | Exceção |
|----|------|---------|--------------------|------------------|---------|
| 1 | Calcular seguro | Diária 100 | Seguro: 5.0 | Seguro: 5.0 | Não |
| 2 | Alugar veículo disponível | alugar() | Alugado. | Alugado. | Não |
| 3 | Alugar veículo já alugado | alugar() de novo | Veículo indisponível. | Veículo indisponível. | VeiculoIndisponivelException |
| 4 | Diária negativa | setValorDiaria(-10) | Diária deve ser positiva. | Diária deve ser positiva. | DadoInvalidoException |
| 5 | Veículo novo | isDisponivel() | true | A testar | Não |
| 6 | Devolver e alugar de novo | devolver(), alugar() | Alugado novamente. | A testar | Não |
| 7 | Placa em branco | placa "" | Placa obrigatória. | A testar | DadoInvalidoException |
| 8 | Modelo em branco | setModelo("") | Modelo obrigatório. | A testar | DadoInvalidoException |
