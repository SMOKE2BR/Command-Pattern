# Command Pattern - Java

Este projeto demonstra o uso do **padrão de projeto Command** em Java, aplicado a um sistema de biblioteca para empréstimo e devolução de livros.

## 📌 Estrutura

- **Interface**
  - `Comando` → define os métodos `executar` e `desfazer`.

- **Classes concretas (Commands)**
  - `EmprestarLivroComando` → encapsula a ação de emprestar um livro.
  - `DevolverLivroComando` → encapsula a ação de devolver um livro.

- **Receiver**
  - `Livro` → representa o objeto que sofre as ações (emprestar/devolver).

- **Invoker**
  - `Bibliotecario` → executa comandos e mantém histórico para desfazer.

- **Classe de execução**
  - `Main` → demonstra o uso dos comandos e o controle de desfazer.

## 🚀 Como executar

1. Abra o projeto no **IntelliJ IDEA**.
2. Certifique-se de que os arquivos estão em `src/command`.
3. Execute a classe `Main`.

## 💻 Saída esperada

Livro emprestado: Design Patterns em Java
Livro devolvido: Design Patterns em Java
Livro emprestado: Design Patterns em Java
Livro devolvido: Design Patterns em Java


## 🎯 Objetivo

O padrão **Command** encapsula uma solicitação como um objeto, permitindo parametrizar métodos com diferentes comandos, enfileirar ou registrar solicitações e suportar operações de desfazer.  
Neste exemplo, o `Bibliotecario` executa comandos (`EmprestarLivroComando` e `DevolverLivroComando`) e pode desfazer ações, mantendo flexibilidade e histórico.
