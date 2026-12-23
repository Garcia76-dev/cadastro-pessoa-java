# Cadastro de Pessoa em Java

Programa de console que dá boas-vindas ao usuário, lê seus dados pessoais e os exibe na tela.

## Dados coletados e tipos usados

| Dado          | Tipo     | Leitura               |
|---------------|----------|-----------------------|
| Nome completo | `String` | `scanner.nextLine()`  |
| CPF           | `String` | `scanner.nextLine()`  |
| Idade         | `int`    | `scanner.nextInt()`   |
| Peso          | `double` | `scanner.nextDouble()`|
| Altura        | `double` | `scanner.nextDouble()`|
| Estado civil  | `String` | `scanner.nextLine()`  |

O CPF é guardado como `String` porque pode começar com zero e conter pontos e traço, e não é usado em contas.

O programa usa o padrão brasileiro: digite os números decimais com **vírgula** (ex.: `1,75`).

## Como executar

```bash
cd src
javac CadastroPessoa.java
java CadastroPessoa
```
