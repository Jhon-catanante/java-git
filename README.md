# Cadastro de Professores | Spring Boot

Aplicação web simples em Spring Boot para cadastrar e listar professores (nome, e-mail, disciplina
e idade).

## Sobre

Usei este projeto para entender o ciclo básico de uma aplicação web
em Java: subir o servidor, receber um formulário via `POST`, guardar os dados e devolvê-los em uma
página via `GET`. Também foi onde pratiquei o fluxo de versionamento com Git e GitHub em um
projeto Java.

## O que pratiquei

- Estrutura de um projeto Spring Boot com Maven
- Controllers com `@GetMapping` e `@PostMapping`
- Modelo de domínio (`Professor`)
- Versionamento com Git

## Próximo passo

Este projeto guarda os dados em memória e monta o HTML dentro do controller. Nos projetos seguintes
evoluí essa base para persistência com Spring Data JPA, templates Thymeleaf e camadas separadas,
como na [API da Biblioteca Escolar](https://github.com/Jhon-catanante/biblioteca-).

## Stack

Java, Spring Boot, Spring Web MVC, Thymeleaf e Maven.

## Autor

**João Victor Catanante**: [GitHub](https://github.com/Jhon-catanante)
