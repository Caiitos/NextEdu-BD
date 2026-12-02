[README.md](https://github.com/user-attachments/files/35764584/README.md)
<div align="center">

# NextEdu-BD

### API REST para uma plataforma educacional

Gerenciamento de alunos, professores, cursos, módulos, aulas e matrículas.

<br>

![Java](https://img.shields.io/badge/Java-17%2B-orange?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.3-6DB33F?logo=springboot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.x-4479A1?logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.9%2B-C71A36?logo=apachemaven&logoColor=white)
![API](https://img.shields.io/badge/API-REST-24527A)
![Status](https://img.shields.io/badge/status-MVP%20funcional-blue)

</div>

---

## Sobre o projeto

O **NextEdu-BD** é o backend de uma plataforma de ensino online. A aplicação disponibiliza endpoints REST para administrar usuários e organizar cursos em módulos e aulas, além de controlar as matrículas dos alunos.

O projeto foi desenvolvido com **Java e Spring Boot**, utilizando **Spring Data JPA** para persistência e **MySQL** como banco de dados relacional.

> **Estado atual:** núcleo funcional da API (MVP). As operações principais de cadastro, consulta, atualização e matrícula foram verificadas manualmente pelo Postman. A aplicação ainda não possui autenticação ou autorização e não deve ser publicada aberta na internet.

## Índice

- [Funcionalidades](#-funcionalidades)
- [Tecnologias](#-tecnologias)
- [Arquitetura](#-arquitetura)
- [Modelo de dados](#-modelo-de-dados)
- [Começando](#-começando)
- [Configuração](#-configuração)
- [Executando a aplicação](#-executando-a-aplicação)
- [Testes](#-testes)
- [Endpoints](#-endpoints)
- [Exemplos de requisições](#-exemplos-de-requisições)
- [Regras de negócio](#-regras-de-negócio)
- [Integração com Vue](#-integração-com-vue)
- [Limitações e próximos passos](#-limitações-e-próximos-passos)

## Funcionalidades

- [x] Cadastro, consulta e atualização de alunos.
- [x] Cadastro, consulta e atualização de professores.
- [x] Desativação lógica de alunos e professores.
- [x] Verificação de e-mail único entre os tipos de usuário.
- [x] Armazenamento de senhas com BCrypt.
- [x] Cadastro e gerenciamento de cursos.
- [x] Publicação e alteração do status de cursos.
- [x] Organização de cursos em módulos e aulas.
- [x] Matrícula de alunos em cursos publicados.
- [x] Controle do status das matrículas.
- [x] Validação dos dados recebidos e tratamento centralizado de erros.
- [x] Configuração de CORS para integração com frontend Vue.

## Tecnologias

| Tecnologia | Utilização |
|---|---|
| Java 17+ | Linguagem de programação |
| Spring Boot 4.1.3 | Estrutura principal da aplicação |
| Spring Web MVC | Criação dos endpoints REST |
| Spring Data JPA | Persistência e consultas |
| Hibernate | Implementação ORM utilizada pelo JPA |
| Jakarta Bean Validation | Validação dos DTOs |
| Spring Security Crypto | Codificação de senhas com BCrypt |
| MySQL 8 | Banco de dados principal |
| H2 | Banco em memória para testes |
| Maven | Gerenciamento de dependências e build |

## Arquitetura

A API utiliza uma **arquitetura monolítica em camadas**. Os módulos fazem parte da mesma aplicação Spring Boot, mas cada camada possui uma responsabilidade específica.

```mermaid
flowchart TD
    A[Cliente HTTP<br/>Postman ou Vue] --> B[Controller]
    B --> C[DTO e validação]
    C --> D[Service<br/>Regras de negócio]
    D --> E[Repository<br/>Spring Data JPA]
    E --> F[(MySQL)]
    F --> E --> D --> B --> A
```

### Responsabilidade das camadas

| Camada | Responsabilidade |
|---|---|
| **Controller** | Recebe requisições HTTP e encaminha as operações. |
| **DTO** | Define os dados aceitos e devolvidos pela API. |
| **Service** | Executa as regras de negócio e coordena as operações. |
| **Repository** | Consulta e persiste os dados por meio do JPA. |
| **Entity** | Representa as entidades e seus relacionamentos no banco. |
| **Config** | Reúne configurações, como CORS e codificação de senhas. |
| **Exceptions** | Centraliza exceções e respostas de erro. |

### Organização dos pacotes

```text
src/main/java/com/example/nextedubd/
├── config/
│   ├── CorsConfig.java
│   └── PasswordConfig.java
├── controllers/
│   ├── content/
│   └── user/
├── dtos/
│   ├── content/
│   └── users/
├── entities/
│   ├── content/
│   └── users/
├── enums/
├── exceptions/
├── repositories/
│   ├── content/
│   └── users/
├── services/
│   ├── content/
│   └── users/
└── NextEduBdApplication.java
```

## Modelo de dados

O modelo separa os dados comuns de usuários dos dados específicos de alunos e professores. `Aluno` e `Professor` herdam de `Usuario`.

```mermaid
classDiagram
    Usuario <|-- Aluno
    Usuario <|-- Professor
    Professor "1" --> "0..*" Curso : cria
    Curso "1" --> "0..*" Modulo : organiza
    Modulo "1" --> "0..*" Aula : contém
    Aluno "1" --> "0..*" Matricula : realiza
    Curso "1" --> "0..*" Matricula : recebe
```

- **Usuario:** informações comuns, como nome, e-mail, senha e situação da conta.
- **Aluno:** representa o estudante e suas matrículas.
- **Professor:** representa o responsável pela criação dos cursos.
- **Curso:** reúne módulos e matrículas.
- **Modulo:** organiza as aulas de um curso.
- **Aula:** armazena os dados e o conteúdo de uma aula.
- **Matricula:** associa um aluno a um curso e registra o status dessa relação.

## Começando

### Pré-requisitos

Antes de executar o projeto, instale:

- **JDK 17 ou superior**;
- **Maven 3.9 ou superior**;
- **MySQL 8**;
- Uma IDE Java, como IntelliJ IDEA, ou um terminal.

### 1. Obter o projeto

Clone o repositório:

```bash
git clone <URL_DO_REPOSITORIO>
cd NextEdu-BD
```

Substitua `<URL_DO_REPOSITORIO>` pelo endereço HTTPS ou SSH do repositório no GitHub.

### 2. Criar o banco de dados

No MySQL, execute:

```sql
CREATE DATABASE nextedubd
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;
```

A configuração padrão da aplicação espera o MySQL em `localhost:8081`, com o schema `nextedubd` e usuário `root`. Se o seu MySQL estiver em outra porta ou usar outro usuário, ajuste as variáveis de ambiente da próxima etapa.

## Configuração

A aplicação permite configurar a conexão sem deixar a senha do banco escrita no código.

### Windows PowerShell

Execute no terminal que será usado para iniciar a API:

```powershell
$env:DB_URL="jdbc:mysql://localhost:8081/nextedubd?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC"
$env:DB_USERNAME="root"
$env:DB_PASSWORD="SUA_SENHA_MYSQL"
$env:SERVER_PORT="9090"
```

### Linux / macOS

```bash
export DB_URL="jdbc:mysql://localhost:8081/nextedubd?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC"
export DB_USERNAME="root"
export DB_PASSWORD="SUA_SENHA_MYSQL"
export SERVER_PORT="9090"
```

### Variáveis disponíveis

| Variável | Padrão | Descrição |
|---|---|---|
| `DB_URL` | `jdbc:mysql://localhost:8081/nextedubd...` | URL de conexão com o MySQL. |
| `DB_USERNAME` | `root` | Usuário do banco. |
| `DB_PASSWORD` | vazio | Senha do banco. |
| `SERVER_PORT` | `9090` | Porta HTTP da API. |
| `DDL_AUTO` | `update` | Estratégia de atualização do schema pelo Hibernate. |
| `SHOW_SQL` | `false` | Exibe ou oculta SQL no console. |
| `CORS_ALLOWED_ORIGINS` | `http://localhost:5173,http://127.0.0.1:5173` | Origens permitidas pelo CORS. |

> **Importante:** não faça commit de senhas, tokens ou credenciais. Faça backup do banco antes de conectar esta versão a uma base que já contenha dados importantes. `ddl-auto=update` não substitui uma ferramenta de migração de schema.

## Executando a aplicação

Na pasta raiz do projeto, execute:

```bash
mvn spring-boot:run
```

Se estiver usando IntelliJ IDEA:

1. Abra a pasta do projeto.
2. Importe ou confirme o projeto como Maven.
3. Aguarde o Maven baixar e resolver as dependências.
4. Configure as variáveis de ambiente na configuração de execução.
5. Execute a classe `NextEduBdApplication`.

Quando a aplicação iniciar, a URL-base será:

```text
http://localhost:9090/api
```

## Testes

Para executar os testes automatizados:

```bash
mvn test
```

O perfil de teste utiliza **H2 em memória**, sem precisar conectar ao MySQL. A suíte automatizada atual verifica a inicialização do contexto Spring e o funcionamento básico do BCrypt.

Além disso, os endpoints e os fluxos principais foram testados manualmente no Postman durante a validação do projeto. A cobertura automatizada ainda precisa ser ampliada para contemplar Controllers, Services, regras de negócio e integração com o banco.

## Endpoints

**URL-base:** `http://localhost:9090/api`

### Alunos — `/alunos`

| Método | Rota | Descrição |
|---|---|---|
| `POST` | `/alunos` | Cadastrar aluno |
| `GET` | `/alunos` | Listar alunos |
| `GET` | `/alunos/{id}` | Buscar aluno por ID |
| `PUT` | `/alunos/{id}` | Atualizar nome e e-mail |
| `DELETE` | `/alunos/{id}` | Desativar aluno |

### Professores — `/professores`

| Método | Rota | Descrição |
|---|---|---|
| `POST` | `/professores` | Cadastrar professor |
| `GET` | `/professores` | Listar professores |
| `GET` | `/professores/{id}` | Buscar professor por ID |
| `PUT` | `/professores/{id}` | Atualizar dados do professor |
| `DELETE` | `/professores/{id}` | Desativar professor |

### Cursos — `/cursos`

| Método | Rota | Descrição |
|---|---|---|
| `POST` | `/cursos` | Criar curso (inicia como `RASCUNHO`) |
| `GET` | `/cursos` | Listar cursos |
| `GET` | `/cursos/{id}` | Buscar curso por ID |
| `GET` | `/cursos/professor/{idProfessor}` | Listar cursos de um professor |
| `PUT` | `/cursos/{id}` | Atualizar curso |
| `PATCH` | `/cursos/{id}/status` | Alterar status do curso |

### Módulos — `/modulos`

| Método | Rota | Descrição |
|---|---|---|
| `POST` | `/modulos` | Criar módulo |
| `GET` | `/modulos/{id}` | Buscar módulo por ID |
| `GET` | `/modulos/curso/{idCurso}` | Listar módulos de um curso |
| `PUT` | `/modulos/{id}` | Atualizar módulo |
| `DELETE` | `/modulos/{id}` | Excluir módulo sem aulas |

### Aulas — `/aulas`

| Método | Rota | Descrição |
|---|---|---|
| `POST` | `/aulas` | Criar aula |
| `GET` | `/aulas/{id}` | Buscar aula por ID |
| `GET` | `/aulas/modulo/{idModulo}` | Listar aulas de um módulo |
| `PUT` | `/aulas/{id}` | Atualizar aula |
| `DELETE` | `/aulas/{id}` | Excluir aula |

### Matrículas — `/matriculas`

| Método | Rota | Descrição |
|---|---|---|
| `POST` | `/matriculas` | Matricular aluno em curso publicado |
| `GET` | `/matriculas/{id}` | Buscar matrícula por ID |
| `GET` | `/matriculas/aluno/{idAluno}` | Listar matrículas de um aluno |
| `GET` | `/matriculas/curso/{idCurso}` | Listar matrículas de um curso |
| `PATCH` | `/matriculas/{id}/status` | Alterar status da matrícula |

## Exemplos de requisições

As requisições abaixo usam `Body > raw > JSON` no Postman e o cabeçalho `Content-Type: application/json`.

> Os IDs dos exemplos são ilustrativos. Utilize os IDs retornados pela sua própria API.

### 1. Cadastrar aluno

`POST /api/alunos`

```json
{
  "nome": "Ana Silva",
  "email": "ana@example.com",
  "senha": "SenhaSegura123!"
}
```

### 2. Cadastrar professor

`POST /api/professores`

```json
{
  "nome": "João Souza",
  "email": "joao@example.com",
  "senha": "SenhaSegura123!",
  "especialidade": "Java e Spring",
  "descricao": "Desenvolvedor e instrutor"
}
```

### 3. Criar curso

`POST /api/cursos`

```json
{
  "titulo": "Java com Spring Boot",
  "descricao": "Fundamentos de desenvolvimento de APIs REST",
  "cargaHoraria": 40,
  "nivel": "INICIANTE",
  "idProfessor": 1
}
```

O curso começa como `RASCUNHO`. Para publicá-lo:

`PATCH /api/cursos/1/status`

```json
{
  "status": "PUBLICADO"
}
```

### 4. Criar módulo

`POST /api/modulos`

```json
{
  "titulo": "Introdução ao Spring",
  "descricao": "Primeiros passos com Spring Boot",
  "ordem": 1,
  "idCurso": 1
}
```

### 5. Criar aula

`POST /api/aulas`

```json
{
  "titulo": "O que é Spring Boot?",
  "conteudo": "Introdução ao framework Spring Boot",
  "duracao": 15,
  "descricao": "Apresentação inicial",
  "urlVideo": "https://example.com/video-1",
  "ordem": 1,
  "idModulo": 1
}
```

### 6. Matricular aluno

`POST /api/matriculas`

```json
{
  "idAluno": 1,
  "idCurso": 1
}
```

### 7. Alterar status da matrícula

`PATCH /api/matriculas/1/status`

```json
{
  "status": "CONCLUIDA"
}
```

## Regras de negócio

1. O e-mail é único entre alunos e professores, pois ambos herdam de `Usuario`.
2. Os e-mails são normalizados com remoção de espaços nas extremidades e conversão para letras minúsculas.
3. As senhas são armazenadas com BCrypt. A senha original e o hash não são devolvidos pela API.
4. Cursos começam como `RASCUNHO`; somente cursos `PUBLICADO` aceitam novas matrículas.
5. O aluno e o professor precisam estar ativos para a criação de uma matrícula.
6. Um aluno não pode possuir duas matrículas para o mesmo curso.
7. Matrículas canceladas permanecem registradas e não podem ser reativadas nesta versão.
8. A ordem do módulo é única dentro do curso; a ordem da aula é única dentro do módulo.
9. O `DELETE` de aluno e professor realiza desativação lógica, preservando o registro.
10. Um módulo que ainda possui aulas não pode ser excluído.

### Status e enums

| Enum | Valores |
|---|---|
| `NivelCurso` | `INICIANTE`, `INTERMEDIARIO`, `AVANCADO` |
| `StatusCurso` | `RASCUNHO`, `PUBLICADO`, `ARQUIVADO` |
| `StatusMatricula` | `ATIVA`, `CONCLUIDA`, `CANCELADA` |
| `TipoUsuario` | `ALUNO`, `PROFESSOR`, `ADM` |

### Códigos HTTP mais comuns

| Código | Significado |
|---|---|
| `200 OK` | Consulta ou atualização concluída. |
| `201 Created` | Recurso criado. |
| `204 No Content` | Operação concluída sem corpo de resposta. |
| `400 Bad Request` | Dados enviados inválidos. |
| `404 Not Found` | Recurso não encontrado. |
| `409 Conflict` | Conflito com uma regra de negócio ou restrição do banco. |

## Integração com Vue

O CORS permite, por padrão, as origens locais:

- `http://localhost:5173`
- `http://127.0.0.1:5173`

Para adicionar ou alterar origens, configure `CORS_ALLOWED_ORIGINS` com uma lista separada por vírgulas.

Exemplo simples de chamada no frontend:

```javascript
const response = await fetch("http://localhost:9090/api/cursos");

if (!response.ok) {
  throw new Error("Falha ao carregar cursos");
}

const cursos = await response.json();
console.log(cursos);
```

## Limitações e próximos passos

A versão atual cobre o núcleo de gerenciamento da plataforma, mas ainda existem funcionalidades importantes a implementar:

- [ ] Autenticação de usuários.
- [ ] Autorização por perfil e por recurso (aluno, professor e administrador).
- [ ] Autenticação baseada em token, como JWT.
- [ ] Confirmação de e-mail e recuperação de senha.
- [ ] Acompanhamento do progresso dos alunos nas aulas.
- [ ] Atividades, avaliações e certificados.
- [ ] Upload e gerenciamento de arquivos.
- [ ] Paginação e filtros nas listagens.
- [ ] Documentação interativa com OpenAPI/Swagger.
- [ ] Ampliação dos testes automatizados.
- [ ] Migrações de banco versionadas com Flyway ou Liquibase.

> **Segurança:** os endpoints ainda não exigem login. BCrypt protege as senhas armazenadas, mas não protege as rotas contra acesso não autorizado. CORS também não substitui autenticação. Não disponibilize a API publicamente antes de implementar autenticação, autorização, HTTPS e uma configuração adequada de segredos.

---

<div align="center">

**NextEdu-BD** — construindo a base de uma plataforma de ensino online.

</div>
