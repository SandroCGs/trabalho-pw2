# Trabalho PW2 - Gerenciador de Coleção de Magic: The Gathering

Backend para gerenciamento de coleção pessoal de cartas de Magic: The Gathering,
desenvolvido como projeto da disciplina de Programação para Web II.

## Arquitetura

Sistema baseado em microserviços, cada um com responsabilidade própria e
persistência independente.

- **auth-service**: cadastro de usuários, login e emissão/validação de tokens JWT.
- **catalog-service**: intermediário com a API do Scryfall, normaliza dados de cartas.
- **collection-service**: guarda a coleção de cada usuário, valida token no
  auth-service e consulta cartas no catalog-service.

Comunicação entre serviços via REST Client.

## Como rodar

Cada serviço é um projeto Quarkus independente, com seu próprio `mvnw`.

    cd auth-service
    ./mvnw quarkus:dev

## Tecnologias

- Java
- Quarkus
- Maven
- JWT
- REST Client