# 📚 Literalura

Aplicação desenvolvida em Java com Spring Boot que permite buscar, registrar e consultar livros a partir da API [Gutendex](https://gutendex.com/), armazenando os dados em um banco de dados PostgreSQL.

---

## 🛠️ Tecnologias utilizadas

- Java 21
- Spring Boot 4
- Spring Data JPA
- PostgreSQL
- Jackson
- API Gutendex

---

## ⚙️ Pré-requisitos

- Java 21 instalado
- PostgreSQL instalado e rodando
- Maven instalado

---

## 🚀 Como rodar o projeto

**1. Clone o repositório:**
```bash
git clone https://github.com/seu-usuario/Literalura.git
```

**2. Configure o banco de dados:**

Crie um banco de dados no PostgreSQL:
```sql
CREATE DATABASE literalura;
```

**3. Configure o `application.properties`:**

Em `src/main/resources/application.properties`, adicione suas credenciais:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/literalura
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha

spring.datasource.driver-class-name=org.postgresql.Driver
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

**4. Execute o projeto:**
```bash
./mvnw spring-boot:run
```

---

## 📋 Funcionalidades

| Opção | Funcionalidade |
|---|---|
| 1 | Buscar livro pelo título |
| 2 | Listar livros registrados |
| 3 | Listar autores registrados |
| 4 | Listar autores vivos em um determinado ano |
| 5 | Listar livros em um determinado idioma |
| 0 | Sair |


É importante se atentar ao livro que deseja adicionar. O Gutendex é conectado a um repositório de livros de domínio público. Logo, apenas se um livro já estiver em domínio público irá ser encontrado.
---

## 📁 Estrutura do projeto

```
src/main/java/br/com/alura/literalura
├── LiteraluraApplication.java
├── DTO
│   ├── AutorDTO.java
│   ├── DadosBusca.java
│   └── LivroDTO.java
├── models
│   ├── AutorModel.java
│   └── LivroModel.java
├── principal
│   └── Principal.java
├── repository
│   ├── AutorRepository.java
│   └── LivroRepository.java
└── service
    └── ConsultaAPI.java
```

---

## 📸 Screenshots

Menu inicial
<br>
<img width="614" height="285" alt="image" src="https://github.com/user-attachments/assets/3f2d40d8-f9a4-4fe7-aa7a-f6170ba17826" />

Erro ao inserir valor inválido
<br>
<img width="521" height="369" alt="image" src="https://github.com/user-attachments/assets/b672e6ec-fbdf-46d8-909a-85f45166c051" />

Adicionando livro
<br>
<img width="499" height="290" alt="image" src="https://github.com/user-attachments/assets/0a7a365e-503b-494d-a731-1ac24411905a" />

Listando livros
<br>
<img width="537" height="265" alt="image" src="https://github.com/user-attachments/assets/58e518bb-a8db-4fd5-ae0f-0caa8afd13a1" />

Listando autores
<br>
<img width="426" height="215" alt="image" src="https://github.com/user-attachments/assets/84723c02-ee6b-4fb9-9481-3ec17670c99c" />

Listando autores vivos de acordo com o ano selecionado (Escolhi 1850)
<br>
<img width="418" height="204" alt="image" src="https://github.com/user-attachments/assets/ea645087-edab-4d41-9b9e-ef80367fb039" />

Listando livros com o idioma selecionado (Escolhi EN)
<br>
<img width="495" height="268" alt="image" src="https://github.com/user-attachments/assets/7317aa7f-2425-4abb-8a4b-be342e0f09f4" />

---

## 👨‍💻 Autor

Desenvolvido como parte do desafio da [Alura](https://www.alura.com.br/).
