# 📚 Atividade de Programação Orientada a Objetos (Java)

## 🧠 Objetivo

Esta atividade tem como objetivo praticar os conceitos de **Programação Orientada a Objetos (POO)** em Java, através da modelagem de um sistema de postagens e comentários, simulando o funcionamento básico de uma rede social.

---

## 🏗️ Estrutura da Atividade

O exercício consiste na criação de três partes principais:

### 1. Classe `Comentarios`
A classe `Comentarios` representa um comentário feito em uma postagem.

- Atributos (exemplo):
  - autor
  - texto
  - data

- Métodos:
  - Construtor
  - Getters e Setters
  - Método `toString()`

---

### 2. Classe `Postagens`
A classe `Postagens` representa uma postagem e deve permitir múltiplos comentários.

- Atributos:
  - autor
  - conteúdo
  - data
  - lista de comentários (`ArrayList<Comentarios>`)

- Métodos:
  - Construtor
  - Getters e Setters
  - `toString()`
  - Método para adicionar comentários
  - Método para exibir comentários

---

### 3. Classe Principal (`Main`)
Responsável por:

- Instanciar objetos manualmente (**hard code**)
- Criar postagens
- Criar comentários
- Associar comentários às postagens
- Exibir os dados no console

---

## ⚙️ Regras da Atividade

- Uma postagem pode ter **quantidade indefinida de comentários**
- Os objetos devem ser criados manualmente (sem entrada do usuário)
- A saída deve ser exibida no console conforme o exemplo do professor

---

## 🧩 Conceitos de POO Trabalhados

O professor avalia fortemente os seguintes princípios:

### 🔹 Organização
Cada classe deve ter sua responsabilidade bem definida.

### 🔹 Coesão
Cada classe deve representar apenas um conceito (Postagem ou Comentário).

### 🔹 Encapsulamento
- Atributos privados
- Acesso via getters e setters

### 🔹 Reuso
A classe `Comentarios` pode ser reutilizada em várias postagens.

### 🔹 Flexibilidade
Uso de `ArrayList` permite adicionar quantos comentários quiser.

### 🔹 Delegação
Cada classe deve cuidar de suas próprias responsabilidades (ex: Postagem gerencia seus comentários).

---

## 💻 Exemplo de Funcionamento

- Criar uma postagem
- Criar vários comentários
- Associar os comentários à postagem
- Exibir tudo no console

Saída esperada:
- Dados da postagem
- Lista de comentários relacionados

---

## 🎯 Objetivo do Professor com essa Dinâmica

Essa atividade foi pensada para desenvolver:

- Modelagem de relacionamento entre classes (**1 para muitos**)
- Uso de listas (`ArrayList`)
- Organização e separação de responsabilidades
- Simulação de um sistema real simples

👉 Ou seja: o foco é entender como objetos se relacionam entre si.

---
