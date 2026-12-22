# Agenda de Consultas de uma Clínica em Java

O programa gerencia pacientes, médicos e consultas por meio de um menu interativo no terminal.

## Funcionalidades

1. Cadastrar paciente
2. Cadastrar médico (com especialidade)
3. Agendar consulta
4. Listar consultas do dia
5. Realizar consulta
6. Cancelar consulta
7. Faturamento
8. Sair

## Regras de negócio

- Cada especialidade tem um valor de consulta:
  - `CLINICO_GERAL`: R$ 150,00
  - `PEDIATRA`: R$ 200,00
  - `CARDIOLOGISTA`: R$ 300,00
- Só é possível agendar consultas **no futuro**.
- O horário deve estar entre **08:00 e 18:00**.
- Um médico **não pode ter duas consultas agendadas no mesmo horário**.
- Só é possível **realizar** ou **cancelar** consultas com status `AGENDADA`.
- Cobrança de cada consulta:
  - **Realizada**: valor inteiro da especialidade.
  - **Cancelada com menos de 24 horas de antecedência**: multa de 50% do valor.
  - **Cancelada com 24 horas ou mais** e **agendada**: R$ 0,00.
- O faturamento é a soma dos valores cobrados de todas as consultas.

### Exemplo

Consulta de PEDIATRA (R$ 200,00) marcada para 20/12 às 10:00:

- Realizada: R$ 200,00
- Cancelada em 20/12 às 08:00 (2 h antes): R$ 100,00
- Cancelada em 18/12 às 10:00 (48 h antes): R$ 0,00

## Estrutura do projeto

```
Clinica/
├── Main.java              # Menu interativo (Scanner + while)
├── Clinica.java           # Listas de pacientes, médicos e consultas + regras
├── Consulta.java          # Paciente, médico, data/hora e status
├── Paciente.java
├── Medico.java
├── Especialidade.java     # Enum com o valor da consulta
└── StatusConsulta.java    # Enum: AGENDADA, REALIZADA, CANCELADA
```

### Conceitos praticados

- Enums com valor guardado (`Especialidade`) e enum de status
- Composição (`Consulta` tem `Paciente` e `Medico`)
- `ArrayList` e busca por nome
- `LocalDateTime`, `LocalDate`, `Duration` e `DateTimeFormatter`
- Métodos que calculam sem alterar atributos e métodos que alteram o estado
- Tratamento de entrada inválida com `try / catch`

## Como executar

Pré-requisito: **JDK 11 ou superior**.

```bash
# Na pasta que contém Clinica/
javac Clinica/*.java
java Clinica.Main
```

Datas devem ser digitadas no formato `dd/MM/yyyy` (dia) e `dd/MM/yyyy HH:mm` (data e hora), por exemplo `25/12/2026 10:00`.

## Melhorias futuras

- Impedir cadastro de pacientes e médicos com nome repetido.
- Separar as mensagens de recusa do agendamento (data passada, fora do horário, médico ocupado).
- Salvar os dados em arquivo.
- Testes automatizados com JUnit.

## Autor

Projeto de estudo desenvolvido por **Junior77*.
