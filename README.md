# 📋 Task Manager API

API REST para gerenciamento de tarefas com **autenticação OAuth2 + JWT**, controle de acesso por perfil (**ADMIN** / **USER**) e regras para o ciclo de vida de cada tarefa. Todos os endpoints foram **testados no Postman**.

![Java](https://img.shields.io/badge/Java-25-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.2-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-18-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?style=for-the-badge&logo=docker&logoColor=white)
![Postman](https://img.shields.io/badge/Testado_no-Postman-FF6C37?style=for-the-badge&logo=postman&logoColor=white)

## 🛠 Tecnologias

- **Java 25** e **Spring Boot 4.2** (Web MVC, Data JPA, Validation)
- **Spring Security** com OAuth2 Authorization Server e Resource Server (JWT)
- **PostgreSQL 18** (dev) e **H2** em memória (test)
- **Docker Compose**, **Maven** e **Postman**

## ✨ Funcionalidades

- Login via OAuth2 com token JWT
- Permissões por perfil com `@PreAuthorize`, e um USER só acessa as tarefas pelas quais é responsável
- CRUD de tarefas com paginação, ordenação e busca por nome
- Fluxo de status controlado e bloqueio de tarefas duplicadas
- Validação com Bean Validation e tratamento global de erros

## 📐 Regras de negócio

```mermaid
stateDiagram-v2
    [*] --> CREATED
    CREATED --> IN_PROGRESS: start
    CREATED --> BLOCKED: block (admin)
    IN_PROGRESS --> BLOCKED: block (admin)
    BLOCKED --> IN_PROGRESS: start (só admin)
    IN_PROGRESS --> COMPLETED: conclude
```

- Não é permitido criar duas tarefas com o mesmo nome ou descrição (`409`)
- Tarefa `COMPLETED` não pode ser editada, iniciada nem bloqueada (`409`)
- Só tarefas `CREATED` podem ser excluídas (`409`)
- USER só vê, inicia e conclui as próprias tarefas (`403`)

## 🔗 Endpoints

| Método | Rota | Perfil |
|---|---|---|
| `POST` | `/oauth2/token` | público (Basic Auth do client) |
| `GET` | `/tasks?name=&page=&size=&sort=` | ADMIN |
| `GET` | `/tasks/{id}` | ADMIN, USER* |
| `GET` | `/tasks/mytasks` | USER |
| `POST` | `/tasks` | ADMIN |
| `PUT` | `/tasks/{id}` | ADMIN |
| `PATCH` | `/tasks/{id}/start` | ADMIN, USER* |
| `PATCH` | `/tasks/{id}/block` | ADMIN |
| `PATCH` | `/tasks/{id}/conclude` | ADMIN, USER* |
| `DELETE` | `/tasks/{id}` | ADMIN |
| `GET` | `/users/me` | ADMIN |

\* somente se for o responsável pela tarefa.

**Exemplo de corpo (`POST` / `PUT /tasks`):**

```json
{
  "name": "Implementar refresh token",
  "description": "Adicionar suporte a refresh token na autenticação",
  "responsibleId": 3,
  "estimatedHours": 8
}
```

## 🧪 Testes no Postman

A API foi testada manualmente no Postman, cobrindo autenticação, sucesso, validações, regras de negócio e permissões.

**Login:** `POST /oauth2/token`
- **Authorization:** Basic Auth com `CLIENT_ID` e `CLIENT_SECRET`
- **Body (x-www-form-urlencoded):** `grant_type=password`, `username`, `password`
- **Post-response script**, para salvar o token:
  ```javascript
  pm.environment.set("token", pm.response.json().access_token);
  ```
- **Demais requisições:** Bearer Token `{{token}}`

**Cenários testados:**

| Cenário | Resultado |
|---|---|
| Login válido / senha incorreta | `200` / `400` |
| Requisição sem token | `401` |
| USER acessando rota de ADMIN ou tarefa de outro usuário | `403` |
| Tarefa ou usuário inexistente | `404` |
| Tarefa duplicada ou transição de status inválida | `409` |
| Campos inválidos | `422` com lista de erros por campo |
| Fluxo completo: criar → iniciar → bloquear → desbloquear → concluir | `201` / `200` |
| Excluir tarefa `CREATED` | `204` |

## 🚀 Como executar

```bash
git clone https://github.com/phsantosdeveloper/task-manager-api.git
cd task-manager-api
cp .env.example .env   # preencha CLIENT_ID, CLIENT_SECRET, JWT_DURATION, CORS_ORIGINS e DB_*
```

**Perfil `test` (H2, com dados de exemplo):**
```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=test
```

**Perfil `dev` (Docker + PostgreSQL):**
```bash
docker compose up --build
```

> No perfil `dev`, `ddl-auto=none`: o schema precisa já existir no banco.

## 👤 Usuários de teste

Todos com a senha **`123456`**:

- **ADMIN:** `ana.souza@email.com`, `bruno.lima@email.com`
- **USER:** `carla.mendes@email.com`, `diego.rocha@email.com`, `elisa.martins@email.com`, `felipe.alves@email.com`, `gabriela.costa@email.com`

## 👨‍💻 Autor

**Pedro Henrique**, [github.com/phsantosdeveloper](https://github.com/phsantosdeveloper)
