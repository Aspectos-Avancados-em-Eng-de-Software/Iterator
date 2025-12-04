# Implementação do Padrão de Projeto:  Iterator

O Padrão Iterator é um padrão de projeto comportamental que tem como objetivo fornecer uma maneira de acessar sequencialmente os elementos de um objeto agregado (coleção) sem expor sua representação subjacente. O Iterator permite que os clientes percorram coleções de objetos de maneira uniforme, independentemente da estrutura interna da coleção.

Este padrão é ideal para cenários onde se deseja desacoplar a lógica de travessia da estrutura de dados, permitindo que diferentes tipos de coleções sejam percorridas usando a mesma interface.

## Cenário Aplicado: Gestão de Estoque
Para esta implementação, foi escolhido o cenário de Gestão de Estoque de produtos. 

Este cenário é um exemplo clássico do Padrão Iterator, onde:

- Um Produto é o elemento individual a ser percorrido
- Um Estoque é a coleção de produtos que precisa ser percorrida

O objetivo é realizar operações, como a contagem de produtos disponíveis, tratando a coleção de forma transparente através de uma interface comum (`java.lang.Iterable`).

Os componentes principais do padrão, adaptados ao cenário, são:
- **Agregado (Estoque):** Define a interface para criar um objeto Iterator. No Java, isso é feito implementando `java.lang.Iterable`
- **Iterador (java.util.Iterator):** Define a interface para acessar e percorrer os elementos do Agregado
- **Agregado Concreto (Estoque):**  Implementa a interface do Agregado e retorna uma instância do Iterador Concreto
- **Elemento (Produto)** O objeto contido na coleção
- **Cliente (Inventario):** Utiliza a interface do Iterador para interagir com a coleção, sem se preocupar com a forma como os produtos estão armazenados no Estoque

### Estrutura do Projeto
O projeto foi organizado utilizando a estrutura padrão do Maven.

```
├──pom.xml
└──src/
    ├── main/java/padroescomportamentais/iterator/
    │   └── Estoque.java             
    │   └── Inventario.java   
    │   └── Produto.java                                                    
    └── test/java/padroescomportamentais/iterator/
        └── InventarioTest.java  
```

### Diagrama
![Diagrama Iterator](diagrama_iterator.png)

### Tecnologias Utilizadas
- Java 11: Linguagem de programação principal.
- Maven 3.8+: Ferramenta de automação de build e gerenciamento de dependências.
- JUnit 5: Framework para a escrita e execução de testes unitários