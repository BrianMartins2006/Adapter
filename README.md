# Projeto Adapter Pattern

Este projeto demonstra a implementação do padrão de projeto **Adapter** (Adaptador) em Java. O objetivo é permitir que peças quadradas (`SquarePeg`) sejam encaixadas em buracos redondos (`RoundHole`), algo que seria impossível diretamente devido à incompatibilidade de interfaces.

## Estrutura do Projeto

O projeto está organizado em dois pacotes principais para separar a lógica de negócio da interface/execução:

* **`src/model`**: Contém as classes de domínio e a lógica do padrão Adapter.

  * `RoundHole.java`: Representa o buraco redondo (o Cliente). Espera receber objetos do tipo `RoundPeg`.
  * `RoundPeg.java`: Representa um pino redondo (a classe Compatível/Alvo).
  * `SquarePeg.java`: Representa um pino quadrado (a classe Incompatível/Adaptee).
  * `SquarePegAdapter.java`: O **Adaptador**. Ele "envolve" um pino quadrado e finge ser um pino redondo, convertendo a largura do quadrado em um raio equivalente.
* **`src/view`**: Contém a execução principal.

  * `Main.java`: Classe principal que demonstra o uso do adaptador, tentando encaixar pinos quadrados em um buraco redondo.

## Como o Padrão Adapter é Usado

1. **O Problema**: Temos um `RoundHole` que só aceita `RoundPeg` (através do método `fits(RoundPeg peg)`). Queremos verificar se um `SquarePeg` cabe nele.
2. **A Solução**: Criamos o `SquarePegAdapter`.
   * Ele estende `RoundPeg`, então o `RoundHole` "pensa" que ele é um pino redondo.
   * Ele contém uma instância de `SquarePeg` dentro dele (composição).
   * Quando o `RoundHole` pede o raio (`getRadius()`), o adaptador calcula o raio mínimo necessário para que o quadrado caiba no círculo (usando a fórmula da diagonal do quadrado) e retorna esse valor.
