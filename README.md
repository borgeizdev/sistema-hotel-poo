<div align="center">

# 🏨 Hotel Management System

> Sistema de gerenciamento hoteleiro desenvolvido em **Java**, com controle de reservas, hóspedes e consumo de frigobar.

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![OOP](https://img.shields.io/badge/Paradigma-OOP-blue?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Concluído-brightgreen?style=for-the-badge)
![License](https://img.shields.io/badge/License-MIT-lightgrey?style=for-the-badge)

</div>

---

## 📋 Índice

- [Sobre o Projeto](#-sobre-o-projeto)
- [Funcionalidades](#-funcionalidades)
- [Arquitetura do Sistema](#-arquitetura-do-sistema)
- [Estrutura de Classes](#-estrutura-de-classes)
- [Como Executar](#-como-executar)
- [Exemplo de Uso](#-exemplo-de-uso)
- [Tecnologias](#-tecnologias)
- [Autor](#-autor)

---

## 💡 Sobre o Projeto

O **Hotel Management System** é uma aplicação de console desenvolvida inteiramente em Java com foco em **Programação Orientada a Objetos (POO)**. O sistema simula as operações básicas de um hotel, permitindo que o usuário gerencie quartos, realize e cancele reservas, consulte hóspedes e controle o consumo do frigobar em cada quarto.

O projeto foi construído com ênfase em boas práticas de desenvolvimento, como encapsulamento, separação de responsabilidades e reutilização de código.

---

## ✅ Funcionalidades

| # | Funcionalidade | Descrição |
|---|----------------|-----------|
| 1 | **Reservar Quarto** | Cadastra um hóspede e associa ao quarto desejado |
| 2 | **Cancelar Reserva** | Libera o quarto e zera o consumo registrado |
| 3 | **Listar Reservas** | Exibe todos os quartos ocupados com resumo do hóspede |
| 4 | **Consultar Hóspede** | Mostra os dados de um hóspede em um quarto específico |
| 5 | **Editar Hóspede** | Atualiza nome, e-mail e telefone de um hóspede |
| 6 | **Listar Produtos do Frigobar** | Exibe os produtos disponíveis com preço e estoque |
| 7 | **Registrar Consumo do Frigobar** | Associa consumo de produto a um quarto com validação de estoque |
| 8 | **Calcular Total do Quarto** | Calcula o valor total consumido pelo hóspede |
| 0 | **Sair** | Encerra o sistema |

---

## 🏗️ Arquitetura do Sistema

O sistema é composto por **6 classes** com responsabilidades bem definidas:

```
hotel-management/
│
├── Main.java               # Ponto de entrada da aplicação
├── Hotel.java              # Controlador principal com menu e lógica de negócio
├── Quarto.java             # Entidade quarto com estado de ocupação
├── Hospede.java            # Entidade hóspede com dados de contato
├── ProdutoFrigobar.java    # Entidade produto com preço e estoque
└── ConsumoFrigobar.java    # Entidade de consumo relacionando quarto e produto
```

### Diagrama de Relacionamento

```
Hotel
 ├── Quarto[100]
 │    ├── Hospede
 │    └── valorConsumido
 │
 ├── ProdutoFrigobar[20]
 │
 └── ConsumoFrigobar
      ├── Quarto
      ├── ProdutoFrigobar
      └── quantidadeConsumida
```

---

## 📦 Estrutura de Classes

### `Main`
Ponto de entrada da aplicação. Instancia o `Hotel` e inicia o menu interativo.

---

### `Hotel`
Classe central do sistema. Gerencia os arrays de quartos e produtos do frigobar, e expõe o menu principal com todas as operações disponíveis.

**Atributos:**
- `Quarto[] quartos` — array com 100 quartos pré-inicializados
- `ProdutoFrigobar[] produtosFrigobar` — array com até 20 produtos

**Principais métodos:**
- `menu()` — loop principal com switch-case para navegação
- `reservarQuarto()` — valida disponibilidade e cadastra hóspede
- `cancelarReserva()` — libera quarto ocupado
- `listarReservas()` — percorre e exibe quartos ocupados
- `consultarHospede()` / `editarHospede()` — leitura e atualização de dados
- `registrarConsumoFrigobar()` — valida estoque e registra consumo
- `calcularTotalQuarto()` — retorna valor total consumido no quarto

---

### `Quarto`
Representa um quarto do hotel com controle de ocupação e consumo.

**Atributos:**

| Atributo | Tipo | Descrição |
|----------|------|-----------|
| `numero` | `int` | Número identificador do quarto (1–100) |
| `ocupado` | `boolean` | Indica se o quarto está em uso |
| `hospede` | `Hospede` | Referência ao hóspede atual |
| `valorConsumido` | `double` | Total acumulado de consumo do frigobar |

**Principais métodos:**
- `reservarQuarto(Hospede)` — associa hóspede e marca como ocupado
- `cancelarReserva()` — limpa dados e zera consumo
- `adicionarConsumo(double)` — acumula valor ao total do quarto
- `exibirResumo()` — imprime resumo do quarto no console

---

### `Hospede`
Entidade que representa um hóspede registrado em um quarto.

**Atributos:**

| Atributo | Tipo | Descrição |
|----------|------|-----------|
| `nome` | `String` | Nome completo do hóspede |
| `email` | `String` | Endereço de e-mail |
| `telefone` | `String` | Número de telefone de contato |

**Principais métodos:**
- `exibirDados()` — imprime nome, e-mail e telefone no console
- Getters e Setters para todos os atributos

---

### `ProdutoFrigobar`
Representa um produto disponível no frigobar do hotel.

**Atributos:**

| Atributo | Tipo | Descrição |
|----------|------|-----------|
| `nomeProduto` | `String` | Nome do produto |
| `preco` | `double` | Preço unitário (R$) |
| `quantidade` | `int` | Estoque disponível |

**Produtos pré-cadastrados:**

| Código | Produto | Preço | Estoque |
|--------|---------|-------|---------|
| 0 | Água | R$ 5,00 | 50 |
| 1 | Refrigerante | R$ 8,00 | 40 |
| 2 | Chocolate | R$ 12,00 | 30 |
| 3 | Salgadinho | R$ 10,00 | 25 |

---

### `ConsumoFrigobar`
Registra a relação entre um quarto, um produto e a quantidade consumida.

**Atributos:**

| Atributo | Tipo | Descrição |
|----------|------|-----------|
| `quarto` | `Quarto` | Quarto onde ocorreu o consumo |
| `produto` | `ProdutoFrigobar` | Produto consumido |
| `quantidadeConsumida` | `int` | Quantidade retirada do estoque |

**Principais métodos:**
- `calcularValorConsumo()` — retorna `preço × quantidade`
- `registrarConsumo()` — confirma o registro no console
- `exibirConsumo()` — imprime detalhes completos do consumo

---

## 🚀 Como Executar

### Pré-requisitos

- [Java JDK 8+](https://www.oracle.com/java/technologies/downloads/) instalado
- Terminal ou IDE de sua preferência (IntelliJ IDEA, Eclipse, VS Code)

### Compilando e Executando via Terminal

```bash
# Clone o repositório
git clone https://github.com/borgeizdev/sistema-hotel-poo.git
cd sistema-hotel-poo

# Compile todos os arquivos Java
javac *.java

# Execute a aplicação
java Main
```

### Executando via IDE

1. Importe os arquivos `.java` para um novo projeto Java
2. Defina `Main.java` como classe principal
3. Execute com **Run** (▶)

---

## 🖥️ Exemplo de Uso

```
____________ HOTEL ____________
1 - Reservar quarto
2 - Cancelar reserva
3 - Listar reservas
4 - Consultar hospede
5 - Editar hospede
6 - Listar produtos do frigobar
7 - Registrar consumo do frigobar
8 - Calcular total do quarto
0 - Sair
_______________________________

> 1
Digite o numero do quarto (1 a 100): 5
Digite o nome: João Silva
Digite o email: joao@email.com
Digite o telefone: 11999999999
Reserva realizada com sucesso.

> 7
Digite o numero do quarto: 5
Codigo: 0 | Produto: Agua | Preco: R$ 5.0 | Quantidade: 50
Codigo: 1 | Produto: Refrigerante | Preco: R$ 8.0 | Quantidade: 40
...
Escolha o codigo do produto: 1
Quantidade consumida: 3
Consumo registrado.
Quarto: 5
Produto: Refrigerante
Quantidade: 3
Total: R$ 24.0
```

---

## 🛠️ Tecnologias

- **Java** — linguagem principal
- **Programação Orientada a Objetos** — encapsulamento, composição e coesão
- **java.util.Scanner** — captura de entrada do usuário via console

---

## 👤 Autor

Desenvolvido como projeto prático de **POO com Java**.

Sinta-se à vontade para abrir issues, sugerir melhorias ou fazer um fork! 🚀

---

<div align="center">

Feito com ☕ e Java

</div>
