 <div align="center">

# 📦 Java — Maven & Gson

**A practical Java study exploring Maven dependency management, external library integration, JSON serialization, and deserialization using Gson.**

![Java](https://img.shields.io/badge/Java-25-orange?logo=openjdk)
![Maven](https://img.shields.io/badge/Maven-Build%20Tool-C71A36?logo=apachemaven)
![Gson](https://img.shields.io/badge/Gson-2.13.2-blue)
![Status](https://img.shields.io/badge/Status-Completed-brightgreen)
![Level](https://img.shields.io/badge/Level-Beginner-blue)

**· [🇺🇸 English](#-english) · [🇧🇷 Português](#-português) · [🧭 Learning Roadmap](#-learning-roadmap--roteiro-de-estudos) ·**

</div>

---

<details open>
<summary><strong>🇺🇸 English</strong></summary>

<a id="-english"></a>

### 📖 About

This project explores Maven and external library integration in Java, focusing on dependency management and data conversion using the Gson library.

The practical implementation uses a `Produto` record to represent product information and demonstrates how Java objects can be converted into JSON and reconstructed from JSON.

The study also introduces Maven project organization, dependency configuration through `pom.xml`, and the role of external libraries in Java applications.

### 🎯 Topics Covered

**Maven & Dependency Management**
- **Maven:** Understanding its role in build automation and dependency management.
- **pom.xml:** Configuring project information and external dependencies.
- **Dependencies:** Integrating third-party libraries into Java applications.
- **Build Lifecycle:** Understanding compilation, testing, packaging, and installation.
- **Maven Commands:** Working with `mvn compile`, `mvn test`, `mvn package`, and `mvn install`.

**Gson Library**
- **Gson:** Introduction to an external Java library developed by Google.
- **Library Integration:** Importing and using external classes in Java.
- **Gson Instance:** Creating an instance of the Gson class.
- **Object Conversion:** Working with Java objects and JSON representations.

**Java Records**
- **Record:** Representing product information using a concise data structure.
- **Constructor:** Creating objects by passing values directly to the record.
- **Automatic Components:** Understanding how records provide their components and constructor automatically.

**JSON Serialization**
- **toJson():** Converting Java objects into JSON.
- **JSON Structure:** Understanding how record components are represented in JSON.
- **String Representation:** Storing serialized data in a Java String.

**JSON Deserialization**
- **fromJson():** Reconstructing Java objects from JSON data.
- **Class Reference:** Using `.class` to specify the expected object type.
- **Object Reconstruction:** Converting JSON representations back into Java objects.

### 💻 Practical Examples

**Adding an External Dependency**

Integrating the Gson library through the Maven `pom.xml` file:

```xml
<dependency>
    <groupId>com.google.code.gson</groupId>
    <artifactId>gson</artifactId>
    <version>2.13.2</version>
</dependency>
```

The dependency allows Maven to download and make Gson available to the project.

**Creating the Product Record**

```java
package com.example;

public record Produto(String name, Double price, int amount) {
}
```

The `Produto` record represents a product through its components, automatically providing the canonical constructor and accessor methods.

**Creating a Gson Instance**

```java
import com.google.gson.Gson;

Gson gson = new Gson();
```

The `Gson` instance provides the methods used to convert Java objects and JSON.

**Creating a Product Object**

```java
Produto eletrico = new Produto("Teclado", 150.00, 10);
```

The record constructor receives the product name, price, and quantity.

**Serialization — Java to JSON**

```java
String json = gson.toJson(eletrico);

System.out.println(json);
```

**Output:**

```json
{"name":"Teclado","price":150.0,"amount":10}
```

The `toJson()` method reads the object's components and generates a JSON representation.

**Deserialization — JSON to Java**

```java
Produto produtoConvertido = gson.fromJson(json, Produto.class);
```

The `fromJson()` method reconstructs a Java object from JSON.

The `Produto.class` argument specifies the class that Gson should use when reconstructing the object.

**Verifying the Reconstructed Object**

```java
System.out.println(produtoConvertido);
```

**Output:**

```text
Produto[name=Teclado, price=150.0, amount=10]
```

This demonstrates that JSON data can be converted back into a Java object.

### 🧠 Key Concepts

**Maven and External Libraries**

Maven automates project build processes and manages external dependencies.

Instead of manually downloading and configuring every library, dependencies can be declared in `pom.xml`, allowing Maven to resolve and make them available to the project.

**Libraries vs. Native Java Functionality**

An external library provides reusable functionality developed separately from the Java language itself.

Gson is an example of a library that simplifies JSON conversion without requiring the developer to implement the entire conversion process manually.

**Records and Object Creation**

Java records provide a concise way to represent data.

They automatically generate components, a canonical constructor, and accessor methods, reducing the amount of code needed to create data-oriented classes.

**Serialization vs. Deserialization**

Although both operations work with JSON, they perform opposite conversions.

- **Serialization:** Converts a Java object into a JSON representation.
- **Deserialization:** Converts JSON data into a Java object.

**toJson() vs. fromJson()**

- **toJson():** Receives an object and generates a JSON String.
- **fromJson():** Receives JSON data and reconstructs an object of the specified class.

These operations allow Java applications to exchange and process structured data more efficiently.

</details>

---

<details open>
<summary><strong>🇧🇷 Português</strong></summary>

<a id="-português"></a>

### 📖 Sobre

Este projeto explora Maven e a integração de bibliotecas externas em Java, com foco no gerenciamento de dependências e na conversão de dados utilizando a biblioteca Gson.

A implementação prática utiliza um `record Produto` para representar informações de produtos e demonstra como objetos Java podem ser convertidos em JSON e reconstruídos a partir de JSON.

O estudo também aborda a organização de projetos Maven, a configuração de dependências através do `pom.xml` e o papel das bibliotecas externas em aplicações Java.

### 🎯 Conteúdos Estudados

**Maven e Gerenciamento de Dependências**
- **Maven:** Compreensão de sua função na automação de builds e no gerenciamento de dependências.
- **pom.xml:** Configuração das informações do projeto e das dependências externas.
- **Dependências:** Integração de bibliotecas de terceiros em aplicações Java.
- **Ciclo de Build:** Compreensão das etapas de compilação, testes, empacotamento e instalação.
- **Comandos Maven:** Utilização de comandos como `mvn compile`, `mvn test`, `mvn package` e `mvn install`.

**Biblioteca Gson**
- **Gson:** Introdução a uma biblioteca externa Java desenvolvida pelo Google.
- **Integração de Bibliotecas:** Importação e utilização de classes externas em Java.
- **Instância Gson:** Criação de uma instância da classe Gson.
- **Conversão de Objetos:** Trabalho com objetos Java e representações JSON.

**Java Records**
- **Record:** Representação de informações de produtos utilizando uma estrutura concisa.
- **Construtor:** Criação de objetos passando valores diretamente para o record.
- **Componentes Automáticos:** Compreensão de como records fornecem seus componentes e construtor automaticamente.

**Serialização JSON**
- **toJson():** Conversão de objetos Java para JSON.
- **Estrutura JSON:** Compreensão de como os componentes de um record são representados em JSON.
- **Representação String:** Armazenamento dos dados serializados em uma String Java.

**Desserialização JSON**
- **fromJson():** Reconstrução de objetos Java a partir de dados JSON.
- **Referência de Classe:** Utilização de `.class` para especificar o tipo de objeto esperado.
- **Reconstrução de Objetos:** Conversão de representações JSON novamente para objetos Java.

### 💻 Exemplos Práticos

**Adicionando uma Dependência Externa**

Integração da biblioteca Gson através do arquivo `pom.xml`:

```xml
<dependency>
    <groupId>com.google.code.gson</groupId>
    <artifactId>gson</artifactId>
    <version>2.13.2</version>
</dependency>
```

A dependência permite que o Maven baixe e disponibilize o Gson para o projeto.

**Criando o Record Produto**

```java
package com.example;

public record Produto(String name, Double price, int amount) {
}
```

O record `Produto` representa um produto por meio de seus componentes, fornecendo automaticamente o construtor canônico e os métodos de acesso.

**Criando uma Instância Gson**

```java
import com.google.gson.Gson;

Gson gson = new Gson();
```

A instância de `Gson` disponibiliza os métodos utilizados para converter objetos Java e JSON.

**Criando um Objeto Produto**

```java
Produto eletrico = new Produto("Teclado", 150.00, 10);
```

O construtor do record recebe o nome, o preço e a quantidade do produto.

**Serialização — Java para JSON**

```java
String json = gson.toJson(eletrico);

System.out.println(json);
```

**Resultado:**

```json
{"name":"Teclado","price":150.0,"amount":10}
```

O método `toJson()` lê os componentes do objeto e gera uma representação em JSON.

**Desserialização — JSON para Java**

```java
Produto produtoConvertido = gson.fromJson(json, Produto.class);
```

O método `fromJson()` reconstrói um objeto Java a partir de JSON.

O argumento `Produto.class` especifica a classe que o Gson deverá utilizar durante a reconstrução do objeto.

**Verificando o Objeto Reconstruído**

```java
System.out.println(produtoConvertido);
```

**Resultado:**

```text
Produto[name=Teclado, price=150.0, amount=10]
```

Isso demonstra que os dados JSON podem ser convertidos novamente em um objeto Java.

### 🧠 Conceitos Importantes

**Maven e Bibliotecas Externas**

Maven automatiza processos de build e gerencia dependências externas.

Em vez de baixar e configurar manualmente cada biblioteca, podemos declarar as dependências no `pom.xml`, permitindo que o Maven resolva e disponibilize esses recursos ao projeto.

**Bibliotecas vs. Funcionalidades Nativas do Java**

Uma biblioteca externa fornece funcionalidades reutilizáveis desenvolvidas separadamente da própria linguagem Java.

O Gson é um exemplo de biblioteca que simplifica a conversão de JSON sem exigir que o desenvolvedor implemente manualmente todo o processo de conversão.

**Records e Criação de Objetos**

Os records do Java oferecem uma maneira concisa de representar dados.

Eles geram automaticamente componentes, um construtor canônico e métodos de acesso, reduzindo a quantidade de código necessária para criar classes voltadas ao armazenamento de dados.

**Serialização vs. Desserialização**

Embora ambas as operações trabalhem com JSON, elas realizam conversões opostas.

- **Serialização:** Converte um objeto Java em uma representação JSON.
- **Desserialização:** Converte dados JSON em um objeto Java.

**toJson() vs. fromJson()**

- **toJson():** Recebe um objeto e gera uma String em formato JSON.
- **fromJson():** Recebe dados JSON e reconstrói um objeto da classe especificada.

Essas operações permitem que aplicações Java troquem e processem dados estruturados com maior facilidade.

</details>

---

## 🛣️ Learning Roadmap / Roteiro de Estudos

<a id="-learning-roadmap--roteiro-de-estudos"></a>

### Maven & Dependency Management / Maven e Gerenciamento de Dependências

- [x] Understand the purpose of Maven / Compreender a finalidade do Maven.
- [x] Configure a Maven project / Configurar um projeto Maven.
- [x] Understand the `pom.xml` structure / Compreender a estrutura do `pom.xml`.
- [x] Add external dependencies / Adicionar dependências externas.
- [x] Understand Maven build lifecycle commands / Compreender os comandos do ciclo de build do Maven.
- [x] Understand the role of external libraries / Compreender o papel das bibliotecas externas.

### Gson & JSON

- [x] Integrate Gson into a Maven project / Integrar o Gson em um projeto Maven.
- [x] Create a Gson instance / Criar uma instância de Gson.
- [x] Understand Java records / Compreender os records do Java.
- [x] Create a product record / Criar um record de produto.
- [x] Serialize Java objects using `toJson()` / Serializar objetos Java utilizando `toJson()`.
- [x] Understand JSON object representation / Compreender a representação de objetos em JSON.
- [x] Deserialize JSON using `fromJson()` / Desserializar JSON utilizando `fromJson()`.
- [x] Specify object types using `.class` / Especificar tipos de objetos utilizando `.class`.
- [x] Reconstruct Java objects from JSON / Reconstruir objetos Java a partir de JSON.

### Practical Implementation / Implementação Prática

- [x] Configure Gson as a Maven dependency / Configurar Gson como dependência Maven.
- [x] Create the `Produto` record / Criar o record `Produto`.
- [x] Instantiate a product object / Instanciar um objeto de produto.
- [x] Convert a Java object into JSON / Converter um objeto Java para JSON.
- [x] Reconstruct a Java object from JSON / Reconstruir um objeto Java a partir de JSON.
- [x] Display the converted data / Exibir os dados convertidos.

---

<div align="center">

## 🚀 Next Steps / Próximos Passos

**English**

Continue exploring Maven by understanding plugins, dependency configuration, and project structure. Then move on to Spring Boot and REST API development, applying the knowledge acquired in Java and Maven.

**Português**

Continuar explorando Maven, aprofundando o entendimento sobre plugins, configuração de dependências e estrutura de projetos. Em seguida, avançar para Spring Boot e desenvolvimento de APIs REST, aplicando os conhecimentos adquiridos em Java e Maven.

## 📚 Repository / Repositório

Part of the **Java-Learning-Library**, a collection of practical projects documenting the learning process from Java fundamentals to more advanced concepts.

Parte da **Java-Learning-Library**, uma coleção de projetos práticos que documentam o processo de aprendizagem, desde os fundamentos de Java até conceitos mais avançados.

**Made with ☕, curiosity, and consistency.**

**Feito com ☕, curiosidade e consistência.**

</div>
