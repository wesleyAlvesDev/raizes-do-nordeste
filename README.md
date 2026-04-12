# Raízes do Nordeste - API

Como Executar o Projeto (Passo a Passo)

a) Requisitos Mínimos

- Java: JDK 21 ou superior

- Banco de Dados: PostgreSQL 16 ou superior

- Build Tool: Maven (recomendado) ou Gradle

- Sistema Operacional: Windows, Linux ou macOS

b) Configuração das Variáveis de Ambiente

O projeto utiliza Spring Profiles (dev, homo, prod).

### ==================== DEV ====================
```properties
DATASOURCE_URL=jdbc:postgresql://localhost:5432/raizes_db
DATASOURCE_USERNAME=postgres
DATASOURCE_PASSWORD=123

ADMIN_EMAIL=admin@raizesdonordeste.com.br
ADMIN_ROLE=ADMIN
ADMIN_PASSWORD=12345678

JWT_EXPIRATION_SECONDS=3600
JWT_SECRET_KEY=ddf87322-2aa0-44f8-bba5-8bb65ecacd83
```

### ==================== HOMOLOGAÇÃO / PRODUÇÃO ====================
```properties
DATASOURCE_URL=jdbc:postgresql://seu-host:5432/raizes_db
DATASOURCE_USERNAME=seu_usuario
DATASOURCE_PASSWORD=sua_senha_segura

ADMIN_EMAIL=admin@raizesdonordeste.com.br
ADMIN_PASSWORD=sua_senha_forte

JWT_EXPIRATION_SECONDS=seu-tempo-de-expiracao-do-token
JWT_SECRET_KEY=chave-super-secreta-producao-128-caracteres-ou-mais
```

c) Como Instalar as Dependências

Navegue até a pasta do projeto

> cd raizes-do-nordeste

# Instalar dependências Maven

> mvn clean install -DskipTests

d) Como Criar o Banco de Dados


Abra o pgAdmin, DBeaver ou execute no terminal:

```sql
CREATE DATABASE raizes_db WITH OWNER postgres ENCODING 'UTF8';
```

Verifique se o banco foi criado corretamente.

e) Executar a Aplicação (Ambiente de Desenvolvimento)

Executar com perfil DEV (padrão)

> mvn spring-boot:run

### Ou especificando o perfil explicitamente:

> mvn spring-boot:run -Dspring-boot.run.profiles=dev

No ambiente de desenvolvimento, a propriedade **spring.jpa.hibernate.ddl-auto=update** criará as tabelas automaticamente.

f) Executar em Homologação ou Produção

# Homologação

> mvn spring-boot:run -Dspring-boot.run.profiles=homo

# Produção

> mvn spring-boot:run -Dspring-boot.run.profiles=prod

Ou utilizando o JAR gerado:

Gerar o JAR:

> mvn clean package -DskipTests

# Executar o JAR (exemplo com perfil homo)

> java -jar target/raizes_do_nordeste-0.0.1-SNAPSHOT.jar --spring.profiles.active=homo
> 
g) Como Acessar a Documentação (Swagger)
Após iniciar a aplicação, acesse:

Swagger UI:

> http://localhost:8080/swagger-ui.html

ou

> http://localhost:8080/swagger-ui/index.html

OpenAPI JSON:

> http://localhost:8080/v3/api-docs


Credenciais Padrão (Ambiente DEV)

````text
E-mail: admin@system.com
Senha: 12345678
Role: ADMIN
````

Use essas credenciais para fazer login no endpoint:

> POST /auth/login

---

# Ordem de Execução do Sistema (Fluxo Operacional)

## Visão geral (dependência real)

A ordem correta não é arbitrária — ela segue dependências:

* Produto depende de Unidade
* Estoque depende de Produto + Unidade
* Pedido depende de Cliente + Estoque disponível
* Pagamento depende de Pedido

---

## Fluxo recomendado (estruturado e justificável)

### 1. Autenticação administrativa

* **Ação:** Login com usuário padrão (ADMIN)
* Endpoint:

  ```
  POST /auth/login
  ```
* Objetivo:

    * Obter `access_token`
    * Habilitar operações protegidas

Sem isso → tudo que exige autorização falha (401)

---

### 2. Cadastro de Unidades

* Endpoint:

  ```
  POST /unidades
  ```
* Dependência: token ADMIN
* Motivo:

    * Unidade é base para estoque e pedidos

---

### 3. Cadastro de Associados *(se aplicável no domínio)*

* Endpoint:

    ```
    POST /associados
    ```
* Dependência: unidade

---

### 4. Cadastro de Produtos

* Endpoint:

  ```
  POST /produtos
  ```
* Dependência:

    * Usuário com permissão

---

### 5. Cadastro de Estoque

* Endpoint:

  ```
  POST /estoque
  ```
* Dependência obrigatória:

    * `productId` existente
    * `unitId` existente

> Produto + Unidade + Quantidade + Preço

---

### 6. Cadastro de Cliente

* Endpoint:

  ```
  POST /clientes
  ```
  - Endpoint sem autenticação

---

### 7. Autenticação do Cliente

* Endpoint:

  ```
  POST /auth/login
  ```
* Resultado:

    * Novo `access_token` (contexto cliente)

---

### 8. Criação de Pedido

* Endpoint:

  ```
  POST /pedidos
  ```
* Dependências:

    * Cliente autenticado
    * Produto existente
    * Estoque disponível
    * Unidade válida

---

### 9. Processamento de Pagamento

#### 9.1 Iniciar pagamento

```
POST /pagamentos/{orderId}
```

#### 9.2 Confirmar pagamento

```
POST /pagamentos/{orderId}/confirm
```

* Dependência:

    * Pedido previamente criado

---

# Sequência resumida (ideal para documentação)

```text
1. Login ADMIN
2. Criar Unidade
3. Criar Associado (opcional)
4. Criar Produto
5. Criar Estoque
6. Criar Cliente
7. Login Cliente
8. Criar Pedido
9. Iniciar Pagamento
10. Confirmar Pagamento
```
