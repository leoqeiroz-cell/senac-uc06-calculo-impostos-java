# Sistema de Cálculo de Impostos

[![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Maven](https://img.shields.io/badge/Maven-3.8%2B-C71A36?logo=apachemaven&logoColor=white)](https://maven.apache.org/)
[![Build](https://github.com/leoqeiroz-cell/senac-uc06-calculo-impostos-java/actions/workflows/java-ci.yml/badge.svg)](https://github.com/leoqeiroz-cell/senac-uc06-calculo-impostos-java/actions/workflows/java-ci.yml)
[![License](https://img.shields.io/badge/licen%C3%A7a-MIT-green.svg)](LICENSE)

Sistema de console desenvolvido em Java para demonstrar interfaces,
encapsulamento, polimorfismo e estruturas de dados em um módulo contábil de
cálculo de impostos.

O projeto faz parte da Atividade 3 da UC06 do curso Técnico em Desenvolvimento
de Sistemas do SENAC.

## Funcionalidades

- Cadastro consecutivo de impostos sem limite predefinido.
- Encerramento da entrada pelo comando `pare`.
- Cálculo do PIS pela diferença entre débito e crédito.
- Cálculo do IPI sobre produto, frete, seguro e outras despesas.
- Armazenamento de PIS e IPI em uma única `List<Imposto>`.
- Exibição polimórfica da descrição e do valor de cada imposto.
- Apresentação do total geral dos impostos cadastrados.
- Validação das entradas fornecidas pelo usuário.
- Tratamento monetário com `BigDecimal`.

## Modelagem

```mermaid
classDiagram
    class Imposto {
        <<interface>>
        +getDescricao() String
        +calcularImposto() BigDecimal
    }

    class Pis {
        -BigDecimal totalDebito
        -BigDecimal totalCredito
        +getDescricao() String
        +calcularImposto() BigDecimal
    }

    class Ipi {
        -BigDecimal aliquotaPercentual
        -BigDecimal valorProduto
        -BigDecimal frete
        -BigDecimal seguro
        -BigDecimal outrasDespesas
        +getDescricao() String
        +calcularImposto() BigDecimal
    }

    class Pagamentos {
        -String nomeEmpresa
        -List~Imposto~ impostos
        +adicionarImposto(Imposto) void
        +calcularTotalImpostos() BigDecimal
    }

    Imposto <|.. Pis
    Imposto <|.. Ipi
    Pagamentos "1" o-- "0..*" Imposto
```

A interface `Imposto` define o contrato comum sem impor atributos às classes.
Assim, futuras regras tributárias podem ser incluídas mediante uma nova
implementação, sem alterar a classe `Pagamentos`.

## Tecnologias

- Java 17 ou superior
- Apache Maven
- Apache NetBeans
- GitHub Actions

## Estrutura

```text
.
├── .github/workflows/java-ci.yml
├── documentacao/
│   ├── Diagrama_Classes.puml
│   └── Relatorio_Academico_Atividade_3.docx
├── src/main/java/br/com/senac/impostos/
│   ├── Aplicacao.java
│   ├── modelo/
│   │   ├── Imposto.java
│   │   ├── Ipi.java
│   │   ├── Pagamentos.java
│   │   └── Pis.java
│   └── util/EntradaConsole.java
├── nbactions.xml
└── pom.xml
```

## Como executar

### NetBeans

1. Clone ou baixe este repositório.
2. No NetBeans, selecione **File > Open Project**.
3. Escolha a pasta clonada.
4. Execute a classe `br.com.senac.impostos.Aplicacao`.

### Terminal

```bash
git clone https://github.com/leoqeiroz-cell/senac-uc06-calculo-impostos-java.git
cd senac-uc06-calculo-impostos-java
mvn clean compile exec:java
```

## Fórmulas

| Imposto | Base de cálculo | Fórmula |
|---|---|---|
| PIS | Débito − crédito | Base × 1,65% |
| IPI | Produto + frete + seguro + outras despesas | Base × alíquota informada |

> **Observação acadêmica:** o exemplo do enunciado informa R$ 235,00 para
> `(30.000 − 16.000) × 1,65%`, mas o resultado matemático correto é R$ 231,00.

## Documentação acadêmica

O relatório técnico-acadêmico completo e o diagrama editável em PlantUML estão
disponíveis na pasta [`documentacao`](documentacao/).

## Autor

**Léo Queiroz de Lima**

## Licença

Distribuído sob a licença MIT. Consulte o arquivo [LICENSE](LICENSE).
