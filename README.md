# 🚀 API de Gerenciamento de Tarefas (To-Do List)

![Status](https://img.shields.io/badge/status-em%20desenvolvimento-blue)
![Java](https://img.shields.io/badge/Java-17%2B-blue?logo=java)
![Spring](https://img.shields.io/badge/Spring%20Boot-3.x.x-green?logo=spring)
![Docker](https://img.shields.io/badge/Docker-blue?logo=docker)

Este é um projeto de backend para um aplicativo de lista de tarefas (To-Do List). A aplicação foi desenvolvida como parte de um estudo prático sobre o ecossistema Spring, focando na construção de uma API RESTful completa com arquitetura em camadas e persistência de dados.

O objetivo é aplicar o entendimento dos conceitos fundamentais do Spring Boot, como:
* Injeção de Dependências (DI) e Inversão de Controle (IoC)
* Arquitetura em Camadas (Controller, Service, Repository)
* Criação de endpoints REST (`@RestController`)
* Persistência de dados com Spring Data JPA (`@Entity`, `JpaRepository`)
* Empacotamento da aplicação com **Docker**.

---

## ✨ Features

* **Criar** novas tarefas.
* **Listar** todas as tarefas cadastradas.
* **Buscar** uma tarefa específica por seu ID.
* **Atualizar** o status ou informações de uma tarefa.
* **Deletar** uma tarefa.

---

## 🛠️ Tecnologias Utilizadas

Este projeto foi construído com as seguintes tecnologias:

* **[Java 21](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)**
* **[Spring Boot](https://spring.io/projects/spring-boot)**
* **[Spring Web](https://docs.spring.io/spring-framework/reference/web/webmvc.html)**: Para a criação da API REST.
* **[Spring Data JPA](https://spring.io/projects/spring-data-jpa)**: Para persistência de dados.
* **[H2 Database](https://www.h2database.com/html/main.html)**: Banco de dados relacional em memória.
* **[Docker](https://www.docker.com/)**: Para containerização da aplicação.
* **[Maven](https://maven.apache.org/)**: Gerenciador de dependências e build.

---

## Executando

Você pode executar a aplicação localmente usando o Maven ou via Docker.

### Pré-requisitos

* Java JDK 17 (ou superior) instalado.
* Maven instalado (ou use o wrapper `mvnw`).
* Docker Desktop instalado.

---

### Modo 1: Executando Localmente (via Maven)

1.  **Clonar o repositório:**
    ```bash
    git clone [https://github.com/SEU-USUARIO/SEU-REPOSITORIO.git](https://github.com/SEU-USUARIO/SEU-REPOSITORIO.git)
    cd SEU-REPOSITORIO
    ```

2.  **Execute o projeto:**
    ```bash
    ./mvnw spring-boot:run
    ```

3.  A aplicação estará disponível em `http://localhost:8080`.

---

## API Endpoints

A URL base da API é `http://localhost:8080/api/tarefas`

| Método HTTP | Endpoint | Descrição | Exemplo de Body (JSON) |
| :--- | :--- | :--- | :--- |
| `GET` | `/` | Lista todas as tarefas cadastradas. | N/A |
| `GET` | `/{id}` | Busca uma tarefa específica pelo ID. | N/A |
| `POST` | `/` | Cria uma nova tarefa. | `{"titulo": "Estudar Docker", "descricao": "Fazer o curso da DIO", "concluida": false}` |
| `PUT` | `/{id}` | Atualiza uma tarefa existente. | `{"titulo": "Estudar Docker", "descricao": "Curso concluído!", "concluida": true}` |
| `DELETE` | `/{id}` | Deleta uma tarefa pelo ID. | N/A |

---

## 🗃️ Acessando o Banco de Dados (H2 Console)

**Importante:** O H2 é um banco **em memória**. Quando você executa via Docker, o banco de dados "vive" e "morre" *dentro* do container. Você ainda pode acessá-lo se a aplicação estiver rodando.

1.  **URL:** [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
2.  **Configurações de Login:**
    * **JDBC URL:** `jdbc:h2:mem:testdb`
    * **User Name:** `sa`
    * **Password:** (deixe em branco)
