# Sprint 3 - SOA e WebServices
## CarePlus Hábitos API

API REST desenvolvida em **Java + Spring Boot** para gerenciamento de hábitos saudáveis, com foco em prevenção, acompanhamento de bem-estar e boas práticas de arquitetura em serviços.

---

## Integrantes

- **MATHEUS FARIAS DE LIMA** - RM554254
- **MIGUEL MAURICIO PARRADO PATARROYO** - RM554007
- **VITOR PINHEIRO NASCIMENTO** - RM553693
- **GABRIEL LEÃO** - RM552642
- **PEDRO HENRIQUE NARDACI CHAVES** - RM553988

---

## Descrição do projeto

O projeto **CarePlus Hábitos API** foi desenvolvido para a Sprint 3 da disciplina de **Arquitetura Orientada a Serviços e Web Services**, com o objetivo de ampliar os serviços de saúde digital oferecidos no aplicativo da empresa parceira **CarePlus**, alinhado ao propósito de incentivar vidas mais longas, saudáveis e felizes.

A solução proposta consiste em uma **API REST** capaz de:

- cadastrar beneficiários;
- cadastrar programas de bem-estar;
- inscrever beneficiários em programas;
- registrar check-ins diários;
- consultar progresso de inscrições;
- cancelar inscrições;
- consultar endereço por CEP por meio de serviço externo (**ViaCEP**).

A aplicação foi construída com foco em:

- organização em camadas;
- separação de responsabilidades;
- uso de DTOs, enums e boas práticas;
- validações de entrada;
- tratamento global de erros;
- persistência em banco relacional;
- controle de schema com migrações.

---

## Objetivo da Sprint 3

Desenvolver uma aplicação que **exponha e consuma serviços via WebService REST**, contemplando:

- modelagem das entidades;
- implementação dos endpoints;
- aplicação de regras de negócio;
- persistência em banco de dados;
- uso de migrações com Flyway;
- documentação técnica do projeto;
- representação da arquitetura e diagramas.

---

## Tecnologias utilizadas

- **Java 17**
- **Spring Boot 3.5.14**
- **Spring Web**
- **Spring Data JPA**
- **Bean Validation**
- **Flyway Migration**
- **MySQL**
- **Lombok**
- **Maven / Maven Wrapper**
- **Postman**
- **DBeaver**
- **ViaCEP API**

---

## Arquitetura da solução

A aplicação foi organizada em **camadas**, com separação clara entre responsabilidade de entrada, regra de negócio, persistência e integração externa.

### Camadas principais

- **Controller**  
  Responsável por expor os endpoints REST e receber as requisições HTTP.

- **Service**  
  Responsável pelas regras de negócio e validações específicas do domínio.

- **Repository**  
  Responsável pelo acesso aos dados utilizando Spring Data JPA.

- **Banco de Dados**  
  Persistência em MySQL com controle de schema via Flyway.

- **Integração Externa**  
  Consulta de CEP utilizando a API pública do **ViaCEP**.

- **Tratamento Global de Erros**  
  Padronização das mensagens de erro com `RestControllerAdvice`.

---

## Diagrama de arquitetura

<p align="center">
  <img src="docs/images/diagrama_fundo_branco.png" alt="Diagrama de Arquitetura" width="1000">
</p>

---

## Diagrama de entidades

<p align="center">
  <img src="docs/images/diagramaEntidades.png" alt="Diagrama de Entidades" width="1000">
</p>

---

## Diagrama de casos de uso

<p align="center">
  <img src="docs/images/diagramaCasosDeUso.png" alt="Diagrama de Casos de Uso" width="1000">
</p>

---

## Entidades principais

### Beneficiário
Representa o usuário que participa dos programas de bem-estar.

**Principais atributos:**
- nome
- email
- cpf
- telefone
- endereço
- ativo

### Programa de Bem-Estar
Representa um programa de hábitos saudáveis disponibilizado pela plataforma.

**Principais atributos:**
- título
- descrição
- categoria
- duração em dias
- meta diária
- ativo

### Inscrição em Programa
Representa o vínculo entre um beneficiário e um programa.

**Principais atributos:**
- beneficiário
- programa
- data de inscrição
- status

### Check-in Diário
Representa o registro diário de acompanhamento do beneficiário dentro de uma inscrição ativa.

**Principais atributos:**
- inscrição
- data do check-in
- quantidade realizada
- observação

---

## Regras de negócio implementadas

A API implementa regras para garantir integridade, consistência e aderência aos requisitos do domínio:

- não permitir **CPF duplicado**;
- não permitir **inscrição ativa duplicada** para o mesmo beneficiário e programa;
- não permitir **check-in duplicado na mesma data** para a mesma inscrição;
- não permitir **check-in em inscrição cancelada**;
- não permitir **inscrição de beneficiário inativo**;
- não permitir **inscrição em programa inativo**;
- permitir **cancelamento de inscrição**;
- permitir **inativação lógica** de beneficiários e programas.

---

## Estrutura de pastas

```text
careplus-habitos-api
├── .mvn
├── docs
│   └── images
│       ├── diagrama_fundo_branco.png
│       ├── diagramaCasosDeUso.png
│       └── diagramaEntidades.png
├── src
│   ├── main
│   │   ├── java
│   │   │   └── br.com.fiap.careplus.habitos
│   │   │       ├── beneficiario
│   │   │       ├── programa
│   │   │       ├── inscricao
│   │   │       ├── checkin
│   │   │       ├── endereco
│   │   │       └── infra / exception
│   │   └── resources
│   │       ├── db
│   │       │   └── migration
│   │       └── application.properties
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
````

---

## Endpoints principais

### Serviços gerais

* `GET /health-check`
* `GET /enderecos/{cep}`

### Beneficiários

* `POST /beneficiarios`
* `GET /beneficiarios`
* `GET /beneficiarios/{id}`
* `PUT /beneficiarios`
* `DELETE /beneficiarios/{id}`

### Programas

* `POST /programas`
* `GET /programas`
* `GET /programas/{id}`
* `PUT /programas`
* `DELETE /programas/{id}`

### Inscrições

* `POST /inscricoes`
* `GET /inscricoes`
* `GET /inscricoes/{id}`
* `PUT /inscricoes/{id}/cancelar`
* `GET /inscricoes/{id}/progresso`
* `GET /inscricoes/{id}/checkins`

### Check-ins

* `POST /checkins`

---

## Exemplos de requisições e respostas

## 1. Health-check

### Requisição

```http
GET /health-check
```

### Resposta esperada

```text
API CarePlus Hábitos em funcionamento!
```

---

## 2. Consulta de endereço por CEP

### Requisição

```http
GET /enderecos/01310100
```

### Resposta exemplo

```json
{
  "cep": "01310-100",
  "logradouro": "Avenida Paulista",
  "complemento": "de 612 a 1510 - lado par",
  "bairro": "Bela Vista",
  "localidade": "São Paulo",
  "uf": "SP",
  "erro": null
}
```

---

## 3. Cadastrar beneficiário

### Requisição

```http
POST /beneficiarios
Content-Type: application/json
```

```json
{
  "nome": "Pedro Henrique",
  "email": "pedro.henrique@email.com",
  "cpf": "12345678901",
  "telefone": "11999999999",
  "endereco": {
    "logradouro": "Rua A",
    "numero": "100",
    "complemento": "Casa",
    "bairro": "Centro",
    "cidade": "São Paulo",
    "uf": "SP",
    "cep": "01310100"
  }
}
```

### Resposta exemplo

```json
{
  "id": 1,
  "nome": "Pedro Henrique",
  "email": "pedro.henrique@email.com",
  "cpf": "12345678901",
  "telefone": "11999999999",
  "endereco": {
    "logradouro": "Rua A",
    "numero": "100",
    "complemento": "Casa",
    "bairro": "Centro",
    "cidade": "São Paulo",
    "uf": "SP",
    "cep": "01310100"
  },
  "ativo": true
}
```

---

## 4. Cadastrar programa

### Requisição

```http
POST /programas
Content-Type: application/json
```

```json
{
  "titulo": "Desafio da Hidratação",
  "descricao": "Programa diário para incentivo ao consumo adequado de água.",
  "categoria": "HIDRATACAO",
  "duracaoEmDias": 7,
  "metaDiaria": 8
}
```

### Resposta exemplo

```json
{
  "id": 1,
  "titulo": "Desafio da Hidratação",
  "descricao": "Programa diário para incentivo ao consumo adequado de água.",
  "categoria": "HIDRATACAO",
  "duracaoEmDias": 7,
  "metaDiaria": 8,
  "ativo": true
}
```

---

## 5. Inscrever beneficiário em programa

### Requisição

```http
POST /inscricoes
Content-Type: application/json
```

```json
{
  "beneficiarioId": 1,
  "programaId": 1
}
```

### Resposta exemplo

```json
{
  "id": 1,
  "beneficiarioId": 1,
  "nomeBeneficiario": "Pedro Henrique Atualizado",
  "programaId": 1,
  "tituloPrograma": "Desafio da Hidratação Premium",
  "dataInscricao": "2026-05-03T15:00:32.8827054",
  "status": "ATIVA"
}
```

---

## 6. Registrar check-in diário

### Requisição

```http
POST /checkins
Content-Type: application/json
```

```json
{
  "inscricaoId": 1,
  "dataCheckIn": "2026-05-03",
  "quantidadeRealizada": 8,
  "observacao": "Meta concluída com sucesso"
}
```

### Resposta exemplo

```json
{
  "id": 1,
  "inscricaoId": 1,
  "dataCheckIn": "2026-05-03",
  "quantidadeRealizada": 8,
  "observacao": "Meta concluída com sucesso"
}
```

---

## 7. Consultar progresso da inscrição

### Requisição

```http
GET /inscricoes/1/progresso
```

### Resposta exemplo

```json
{
  "inscricaoId": 1,
  "nomeBeneficiario": "Pedro Henrique Atualizado",
  "tituloPrograma": "Desafio da Hidratação Premium",
  "duracaoEmDias": 14,
  "totalCheckins": 2,
  "percentualConclusao": 14.29,
  "status": "ATIVA"
}
```

---

## 8. Exemplo de erro de negócio

### Requisição

```http
POST /beneficiarios
Content-Type: application/json
```

```json
{
  "nome": "Duplicado",
  "email": "duplicado@email.com",
  "cpf": "12345678901",
  "telefone": "11911111111",
  "endereco": {
    "logradouro": "Rua X",
    "numero": "10",
    "complemento": "",
    "bairro": "Centro",
    "cidade": "São Paulo",
    "uf": "SP",
    "cep": "01310100"
  }
}
```

### Resposta exemplo

```json
{
  "timestamp": "2026-05-03T14:40:33.457237",
  "status": 400,
  "error": "Bad Request",
  "message": "Já existe beneficiário cadastrado com este CPF.",
  "path": "/beneficiarios",
  "details": null
}
```

---

## Banco de dados e migrações

A persistência foi realizada em **MySQL**, com versionamento do schema através do **Flyway**.

### Tabelas criadas

* `beneficiarios`
* `programas_bem_estar`
* `inscricoes_programa`
* `checkins_diarios`
* `flyway_schema_history`

### Migrações aplicadas

* `V1__create-table-beneficiarios.sql`
* `V2__create-table-programas-bem-estar.sql`
* `V3__create-table-inscricoes-programa.sql`
* `V4__create-table-checkins-diarios.sql`
* `V5__create-indexes-and-constraints.sql`
* `V6__alter-column-uf-beneficiarios.sql`

---

## Validação da persistência

Além dos testes no Postman, a persistência foi validada diretamente no **DBeaver**, confirmando:

* criação correta das tabelas;
* aplicação das migrações do Flyway;
* inserção e atualização dos beneficiários;
* inserção e atualização dos programas;
* criação e cancelamento de inscrição;
* registro dos check-ins;
* inativação lógica de beneficiário e programa;
* consistência entre regras de negócio e estado final do banco.

---

## Como executar o projeto

## 1. Clonar o repositório

```bash
git clone <URL_DO_REPOSITORIO>
cd careplus-habitos-api
```

## 2. Configurar o banco de dados

Certifique-se de ter o MySQL em execução.

Você pode criar o banco manualmente:

```sql
CREATE DATABASE IF NOT EXISTS careplus_habitos;
```

## 3. Configurar o `application.properties`

Exemplo:

```properties
spring.application.name=careplus-habitos-api

spring.datasource.url=jdbc:mysql://localhost:3306/careplus_habitos?createDatabaseIfNotExist=true&serverTimezone=America/Sao_Paulo&allowPublicKeyRetrieval=true&useSSL=false
spring.datasource.username=SEU_USUARIO
spring.datasource.password=SUA_SENHA
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

spring.flyway.enabled=true
spring.flyway.locations=classpath:db/migration

server.error.include-message=always
server.error.include-binding-errors=always
server.error.include-stacktrace=never
```

## 4. Executar a aplicação

No Windows:

```bash
mvnw.cmd spring-boot:run
```

Ou, se preferir, executar a classe principal pelo IntelliJ.

## 5. Testar a API

Com a aplicação rodando, utilizar o **Postman** para consumir os endpoints.

---

## Evidências de validação funcional

A API foi validada por meio de testes completos no **Postman**, incluindo:

* consultas gerais;
* CRUD de beneficiários;
* CRUD de programas;
* criação, consulta e cancelamento de inscrições;
* criação e listagem de check-ins;
* consulta de progresso;
* testes de erro e validação de regras de negócio.

Também foi validada a persistência final no **DBeaver**, confirmando a integridade dos registros e a coerência do estado do banco após a execução da bateria de testes.

---

## Aderência ao desafio

A solução proposta está alinhada ao contexto da Sprint 3 e **não infringe as restrições do desafio**, pois não inclui:

* telemedicina;
* análise de sintomas;
* diagnóstico dermatológico por imagem;
* batimentos cardíacos;
* audiometria;
* fisioterapia.

O foco da solução está em **hábitos saudáveis, prevenção, acompanhamento e organização de programas de bem-estar**, dentro do escopo permitido.

---

## Conclusão

A **CarePlus Hábitos API** atende aos objetivos da Sprint 3 ao disponibilizar uma solução REST completa, organizada em camadas, com persistência em banco relacional, consumo de serviço externo, tratamento global de erros, validações de negócio e documentação técnica.

O projeto demonstra a aplicação prática de conceitos de **SOA e Web Services**, contemplando arquitetura, modelagem, implementação, persistência, testes e documentação, de forma coerente com os critérios de avaliação propostos.
