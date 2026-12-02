# OnePiece: orientação a objetos com a tripulação do Chapéu de Palha

Exercício de **orientação a objetos em Java** que modela a tripulação do One Piece. Serve de laboratório para os pilares da POO: **herança**, **classes abstratas**, **interfaces**, **sobrecarga de métodos** e **polimorfismo**, com o código organizado em **pacotes por função**.

Projeto Maven em **Java 21**.

> Projeto de estudo. Personagens e universo pertencem a seus autores.

---

## O modelo

```mermaid
classDiagram
    class Pirata {
        <<abstract>>
        -String nome
        -char orientacao_sexual
    }
    class Ataque {
        <<interface>>
        +atacar()
    }
    class Capitao
    class Espadachin
    class Medico
    class Navegador
    class Arqueologo
    class MonkeyDLuffy
    class RoronoaZoro
    class Chopper
    class Nami
    class Robin
    class Navio
    class GoingMerry {
        -ArrayList~Pirata~ piratas
        +adicionar(Pirata)
    }

    Pirata <|-- Capitao
    Pirata <|-- Espadachin
    Pirata <|-- Medico
    Pirata <|-- Navegador
    Capitao <|-- MonkeyDLuffy
    Espadachin <|-- RoronoaZoro
    Medico <|-- Chopper
    Navegador <|-- Nami
    Arqueologo <|-- Robin
    Navio <|-- GoingMerry
    Ataque <|.. MonkeyDLuffy
    Ataque <|.. RoronoaZoro
    GoingMerry o-- Pirata
```

## Organização em pacotes

```
src/main/java/POO/
├── Pirata.java            # classe abstrata base
├── Ataque.java            # interface com atacar()
├── Main.java              # monta a tripulação e embarca no navio
├── capitao/               # Capitao, MonkeyDLuffy
├── espadachins/           # Espadachin, RoronoaZoro
├── medicos/               # Medico, Chopper
├── navegadores/           # Navegador, Nami
├── arqueologos/           # Arqueologo, Robin
└── navios/                # Navio, GoingMerry
```

Cada função da tripulação tem seu pacote. A classe do personagem estende a classe da função, e a função estende `Pirata`.

## Conceitos na prática

### Classe abstrata (`Pirata`)

```java
public abstract class Pirata {
    private String nome;
    private char orientacao_sexual;
}
```

`Pirata` concentra o que todo tripulante tem em comum e **não pode ser instanciada diretamente**: só existem tipos concretos (capitão, médico...). Os atributos são `private` (encapsulamento) e ainda não têm métodos de acesso.

### Herança em vários níveis

`MonkeyDLuffy → Capitao → Pirata`. A hierarquia de dois níveis separa o que é do papel (`Capitao`) do que é do personagem (`MonkeyDLuffy`).

### Interface (`Ataque`)

```java
public interface Ataque {
    public void atacar();
}
```

Um **contrato**: quem implementa `Ataque` precisa ter um `atacar()`. Só `MonkeyDLuffy` ("Gomo Gomo no") e `RoronoaZoro` ("Santoriu") o implementam, porque nem todo tripulante luta. Por isso o ataque é uma interface, e não um método de `Pirata`.

### Sobrecarga de métodos (`RoronoaZoro`)

```java
public void atacar() { System.out.println("Santoriu"); }
public void atacar(int quantEspadas) { /* 0, 1, 2 ou 3 espadas */ }
```

Mesmo nome, parâmetros diferentes. A versão com quantidade de espadas já tem a estrutura das quatro situações (0 a 3), ainda sem comportamento.

### Polimorfismo (`GoingMerry`)

```java
private ArrayList<Pirata> piratas;
public void adicionar(Pirata p) { piratas.add(p); }
```

A lista é de `Pirata`, então aceita **qualquer subtipo**: Luffy, Nami, Zoro e Chopper entram juntos. É o princípio de programar para o tipo mais geral.

## O que o `Main` faz

Cria Luffy, Zoro, Chopper, Nami, Robin e o Going Merry, e **embarca quatro deles** no navio (Luffy, Nami, Zoro e Chopper). O programa ainda **não imprime nada**: o foco está em montar o modelo.

**Robin não é adicionada ao navio.** `Robin` estende `Arqueologo`, e `Arqueologo` ainda não estende `Pirata`, então o tipo não é aceito por `adicionar(Pirata)`. Essa é uma pendência do modelo (veja abaixo).

## Como rodar

**Pré-requisitos:** JDK 21 e Maven.

```bash
mvn -q compile
java -cp target/classes POO.Main
```

Ou execute `POO.Main` pelo IntelliJ IDEA.

## Pontos de atenção e próximos passos

- Fazer `Arqueologo` estender `Pirata`, para a Robin poder embarcar.
- Dar comportamento ao `atacar(int quantEspadas)` do Zoro.
- Criar construtores e métodos de acesso (`getNome`, `setNome`) para a classe `Pirata`.
- Chamar `atacar()` no `Main` para ver o polimorfismo em ação: quem implementa `Ataque` responde de forma diferente.
- Dar ao `GoingMerry` métodos como listar a tripulação.
- Comparar com [Inheritance](https://github.com/VFSVINI/Inheritance), que explora os mesmos pilares em um domínio de empresa (funcionário e gestor).
