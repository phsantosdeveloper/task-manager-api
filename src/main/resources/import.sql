-- Criadores (id 1 e 2)
INSERT INTO tb_user (name, email, password) VALUES ('Ana Souza', 'ana.souza@email.com', '$2a$10$603bzmMGRjA7XPwUduAIsuvmSRHHz/6PgB6keUrKsiAlxDxJ.kLOW');
INSERT INTO tb_user (name, email, password) VALUES ('Bruno Lima', 'bruno.lima@email.com', '$2a$10$603bzmMGRjA7XPwUduAIsuvmSRHHz/6PgB6keUrKsiAlxDxJ.kLOW');

-- Responsáveis (id 3 a 7)
INSERT INTO tb_user (name, email, password) VALUES ('Carla Mendes', 'carla.mendes@email.com', '$2a$10$603bzmMGRjA7XPwUduAIsuvmSRHHz/6PgB6keUrKsiAlxDxJ.kLOW');
INSERT INTO tb_user (name, email, password) VALUES ('Diego Rocha', 'diego.rocha@email.com', '$2a$10$603bzmMGRjA7XPwUduAIsuvmSRHHz/6PgB6keUrKsiAlxDxJ.kLOW');
INSERT INTO tb_user (name, email, password) VALUES ('Elisa Martins', 'elisa.martins@email.com', '$2a$10$603bzmMGRjA7XPwUduAIsuvmSRHHz/6PgB6keUrKsiAlxDxJ.kLOW');
INSERT INTO tb_user (name, email, password) VALUES ('Felipe Alves', 'felipe.alves@email.com', '$2a$10$603bzmMGRjA7XPwUduAIsuvmSRHHz/6PgB6keUrKsiAlxDxJ.kLOW');
INSERT INTO tb_user (name, email, password) VALUES ('Gabriela Costa', 'gabriela.costa@email.com', '$2a$10$603bzmMGRjA7XPwUduAIsuvmSRHHz/6PgB6keUrKsiAlxDxJ.kLOW');

-- Roles
INSERT INTO tb_role (authority) VALUES ('ROLE_USER');
INSERT INTO tb_role (authority) VALUES ('ROLE_ADMIN');

-- User e Roles
INSERT INTO tb_user_role (user_id, role_id) VALUES (1, 1);
INSERT INTO tb_user_role (user_id, role_id) VALUES (1, 2);
INSERT INTO tb_user_role (user_id, role_id) VALUES (2, 1);
INSERT INTO tb_user_role (user_id, role_id) VALUES (2, 2);
INSERT INTO tb_user_role (user_id, role_id) VALUES (3, 1);
INSERT INTO tb_user_role (user_id, role_id) VALUES (4, 1);
INSERT INTO tb_user_role (user_id, role_id) VALUES (5, 1);
INSERT INTO tb_user_role (user_id, role_id) VALUES (6, 1);
INSERT INTO tb_user_role (user_id, role_id) VALUES (7, 1);

-- Tasks
INSERT INTO tb_task (name, description, status, responsible_id, creator_id, estimated_hours, registration_date, update_date) VALUES ('Configurar ambiente', 'Configurar o ambiente de desenvolvimento e o repositório do projeto', 'COMPLETED', 3, 1, 4, TIMESTAMP WITH TIME ZONE '2026-11-02 09:00:00Z', TIMESTAMP WITH TIME ZONE '2026-11-03 17:00:00Z');
INSERT INTO tb_task (name, description, status, responsible_id, creator_id, estimated_hours, registration_date, update_date) VALUES ('Modelar banco de dados', 'Criar o modelo de entidades e relacionamentos do sistema', 'COMPLETED', 4, 1, 8, TIMESTAMP WITH TIME ZONE '2026-11-03 10:00:00Z', TIMESTAMP WITH TIME ZONE '2026-11-05 15:30:00Z');
INSERT INTO tb_task (name, description, status, responsible_id, creator_id, estimated_hours, registration_date, update_date) VALUES ('CRUD de usuários', 'Implementar os endpoints de cadastro, consulta, edição e exclusão de usuários', 'IN_PROGRESS', 5, 1, 12, TIMESTAMP WITH TIME ZONE '2026-11-06 08:30:00Z', TIMESTAMP WITH TIME ZONE '2026-11-10 11:00:00Z');
INSERT INTO tb_task (name, description, status, responsible_id, creator_id, estimated_hours, registration_date, update_date) VALUES ('CRUD de tasks', 'Implementar os endpoints de cadastro, consulta, edição e exclusão de tasks', 'IN_PROGRESS', 6, 2, 16, TIMESTAMP WITH TIME ZONE '2026-11-06 09:00:00Z', TIMESTAMP WITH TIME ZONE '2026-11-12 14:00:00Z');
INSERT INTO tb_task (name, description, status, responsible_id, creator_id, estimated_hours, registration_date, update_date) VALUES ('Autenticação JWT', 'Adicionar autenticação com Spring Security e tokens JWT', 'BLOCKED', 7, 2, 20, TIMESTAMP WITH TIME ZONE '2026-11-08 13:00:00Z', TIMESTAMP WITH TIME ZONE '2026-11-14 10:00:00Z');
INSERT INTO tb_task (name, description, status, responsible_id, creator_id, estimated_hours, registration_date, update_date) VALUES ('Tratamento de exceções', 'Criar handler global para padronizar as respostas de erro da API', 'CREATED', 3, 1, 6, TIMESTAMP WITH TIME ZONE '2026-11-10 09:00:00Z', TIMESTAMP WITH TIME ZONE '2026-11-10 09:00:00Z');
INSERT INTO tb_task (name, description, status, responsible_id, creator_id, estimated_hours, registration_date, update_date) VALUES ('Validação de dados', 'Adicionar Bean Validation nos DTOs de entrada', 'CREATED', 4, 2, 5, TIMESTAMP WITH TIME ZONE '2026-11-11 10:30:00Z', TIMESTAMP WITH TIME ZONE '2026-11-11 10:30:00Z');
INSERT INTO tb_task (name, description, status, responsible_id, creator_id, estimated_hours, registration_date, update_date) VALUES ('Paginação de tasks', 'Implementar paginação e ordenação na listagem de tasks', 'IN_PROGRESS', 5, 2, 6, TIMESTAMP WITH TIME ZONE '2026-11-13 14:00:00Z', TIMESTAMP WITH TIME ZONE '2026-11-17 16:00:00Z');
INSERT INTO tb_task (name, description, status, responsible_id, creator_id, estimated_hours, registration_date, update_date) VALUES ('Testes unitários', 'Escrever testes unitários para a camada de serviço', 'CREATED', 6, 1, 10, TIMESTAMP WITH TIME ZONE '2026-11-15 08:00:00Z', TIMESTAMP WITH TIME ZONE '2026-11-15 08:00:00Z');
INSERT INTO tb_task (name, description, status, responsible_id, creator_id, estimated_hours, registration_date, update_date) VALUES ('Documentação Swagger', 'Documentar os endpoints da API com SpringDoc OpenAPI', 'CREATED', 7, 2, 4, TIMESTAMP WITH TIME ZONE '2026-11-18 11:00:00Z', TIMESTAMP WITH TIME ZONE '2026-11-18 11:00:00Z');
