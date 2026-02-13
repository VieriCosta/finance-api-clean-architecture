# **💰 Finance API — Clean Architecture**

API financeira desenvolvida com foco em arquitetura enterprise, separação de responsabilidades e boas práticas modernas de backend.

# **🚀 Tecnologias**

* Java 17  
* Spring Boot 3.5  
* PostgreSQL 15 (Docker)  
* Flyway (Database Versioning)  
* Spring Security  
* Spring Validation   
* Swagger OpenAPI  
* Lombok  
* Clean Architecture (UseCase Pattern)

# ** 🏗 Arquitetura**

O projeto foi estruturado utilizando uma abordagem baseada em Clean Architecture simplificada.

presentation  →  application  →  domain
             infrastructure

📌 Camadas
🟣 Presentation

Responsável apenas pela exposição da API (Controllers).

🟢 Application

Contém:

* DTOs (request/response)  
* UseCases  
* Orquestração da regra de negócio

🔵 Domain

Contém:

* Modelos de negócio  
* Interfaces de repositório  
* Regra pura (sem dependência de framework)

🟡 Infrastructure

Contém:

* Implementações JPA  
* Mappers  
* Configurações  
* Persistência              

# **🧱 Estrutura do Projeto**

* com.vieri.finance
* │
* ├── domain
* │   ├── model
* │   └── repository
* │
* ├── application
* │   ├── dto
* │   │   ├── request
* │   │   └── response
* │   └── usecase
* │
* ├── infrastructure
* │   ├── config
* │   └── persistence
* │
* └── presentation
* └── controller

# **🗄 Banco de Dados**

O banco é versionado utilizando Flyway.  
Exemplo de migration:

* V1__create_users_table.sql
* V2__create_accounts_table.sql


As migrations são aplicadas automaticamente na inicialização.

🐳 Executando com Docker  
1️⃣ Subir o PostgreSQL  
docker compose up -d

Banco configurado na porta:

localhost:5433

▶️ Rodando a aplicação
./mvnw spring-boot:run


ou no Windows:

.\mvnw.cmd spring-boot:run

# **📘 Swagger**

Após iniciar:

http://localhost:8080/swagger-ui.html


ou

http://localhost:8080/swagger-ui/index.html

# _**_🔐 Segurança_**_

O projeto utiliza Spring Security.

Durante o desenvolvimento, uma senha é gerada automaticamente:  
Using generated security password: XXXXX


Usuário padrão:

user

📌 Funcionalidades Implementadas

* Criação de conta  
* Listagem de contas  
* Validação com Bean Validation  
* Separação DTO / Domain  
* UseCase Pattern  
* Banco versionado com Flyway  
* Docker para ambiente isolado  

🎯 Objetivo do Projeto

* Este projeto foi desenvolvido com foco em:
* Organização arquitetural
* Boas práticas backend
* Separação clara de camadas
* Base para evolução futura (DDD, Microservices, JWT, Eventos, etc.)

🔮 Próximos Passos

* Implementação de movimentações financeiras (deposit/withdraw)
* Regras de negócio avançadas
* Testes unitários e integração
* JWT Authentication=
* Tratamento global de exceções padronizado
* Paginação e filtros
* Logs estruturados

👨‍💻 Autor

Desenvolvido por Vieri Costa
Projeto voltado para estudo e portfólio profissional.