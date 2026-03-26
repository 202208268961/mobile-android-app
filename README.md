# Diario de Bordo e Manutencao Automotiva

Aplicativo Android em Kotlin com Jetpack Compose, Room e DataStore para controle local de carros, peças e historico de servicos, incluindo alertas de manutencao preventiva por quilometragem e tempo.

## Funcionalidades

- Cadastro de carros (apelido, marca, modelo, placa, ano, km atual)
- Edicao e exclusao de carros cadastrados
- Cadastro de peças por carro com periodicidade por km e/ou meses
- Edicao e exclusao de peças
- Registro de servicos com historico e custo opcional
- Edicao e exclusao de servicos
- Alertas de manutencao no dashboard com status:
  - Em dia
  - Proxima
  - Atrasada
- Preferencias do usuario com DataStore:
  - Antecedencia de alerta por km
  - Antecedencia de alerta por dias
  - Filtro para mostrar somente pendencias
- Validacoes de formularios (placa Mercosul, km nao regressivo, campos obrigatorios)

## Estrutura tecnica

- UI: Jetpack Compose + Navigation Compose
- Banco local: Room
  - Tabelas: `cars`, `parts`, `services`
  - Relacionamentos com chaves estrangeiras
- Preferencias: DataStore Preferences
- Arquitetura: MVVM + Repository

## Como abrir e executar

1. Abra a pasta deste projeto no Android Studio.
2. Aguarde o Gradle sincronizar dependencias.
3. Se necessario, configure o SDK Android 35.
4. Execute o app em emulador ou dispositivo real.

## Regras de manutencao

A logica usa o criterio "o que vencer primeiro":

- Se a peça tiver intervalo por km, calcula km restantes com base no km atual do carro.
- Se a peça tiver intervalo por meses, calcula dias restantes com base na data da ultima troca.
- O ultimo servico da peça vira nova referencia para proximos vencimentos.

Classificacao:

- `Atrasada`: ultrapassou km ou dias
- `Proxima`: dentro da antecedencia configurada
- `Em dia`: fora da janela de alerta

## Testes

Inclui testes unitarios de regra de manutencao em:

- `app/src/test/java/com/autodailyboard/MaintenanceCalculatorTest.kt`
