# Processos Jurídicos API

API REST em Spring Boot para cadastro, consulta, atualização e remoção de processos jurídicos, com persistência em banco H2 em memória.

## Visão geral

Este projeto expõe uma API simples para gerenciar registros de processos judiciais. A aplicação utiliza:

- Spring Boot
- Spring Web MVC
- Spring Data JPA
- H2 Database
- Maven Wrapper

A persistência atual é em memória, então os dados são perdidos quando a aplicação é reiniciada.

## Requisitos

- Java 25
- Maven 3.9+ ou o Maven Wrapper incluído no projeto

## Como executar

### Usando o Maven Wrapper

```bash
./mvnw spring-boot:run
```

No Windows:

```powershell
mvnw.cmd spring-boot:run
```

### Gerando o build

```bash
./mvnw clean package
```

## Acesso à aplicação

- API: `http://localhost:8080`
- Console H2: `http://localhost:8080/h2`

### Configuração do H2

A aplicação usa as configurações abaixo em `src/main/resources/application.properties`:

- URL: `jdbc:h2:mem:banco`
- Usuário: `sa`
- Senha: vazia

## Endpoints

### `GET /buscar-processo`
Busca processos pelo número do processo.

Parâmetro de consulta:

- `numeroProcesso`

Exemplo:

```http
GET /buscar-processo?numeroProcesso=0001234-56.2024.8.26.0100
```

Retorno: lista de processos encontrados.

### `POST /cadastrar`
Cria um novo processo.

Exemplo de payload:

```json
{
  "numeroProcesso": "0001234-56.2024.8.26.0100",
  "clienteVinculado": "João da Silva",
  "posicaoClienteProcesso": "Autor",
  "tribunal": "TJSP",
  "vara": "1ª Vara Cível",
  "comarca": "São Paulo",
  "uf": "SP",
  "classeProcessual": "Procedimento Comum Cível",
  "assunto": "Indenização por danos morais",
  "areaAtuacao": "Cível",
  "status": "Em andamento",
  "valorCausa": 15000.00,
  "nomeMagistradoResponsavel": "Maria Souza",
  "dataAjuizamento": "2026-08-14"
}
```

### `PUT /atualizar/{id}`
Atualiza um processo existente.

Parâmetros:

- `id`: identificador do processo

Exemplo:

```http
PUT /atualizar/1
```

### `DELETE /deletar`
Remove um processo.

Parâmetro de consulta:

- `id`

Exemplo:

```http
DELETE /deletar?id=1
```

## Estrutura do projeto

```text
src/main/java/br/com/empresa/processos_juridicos_api
+-- ProcessosJuridicosApiApplication.java
+-- controller
¦   +-- ProcessoController.java
+-- model
¦   +-- Processo.java
+-- repository
¦   +-- ProcessoRepository.java
+-- service
    +-- ProcessoService.java
```

## Camadas da aplicação

- `controller`: expõe os endpoints HTTP
- `service`: contém a regra de negócio
- `repository`: realiza acesso aos dados com Spring Data JPA
- `model`: representa a entidade persistida no banco

## Observações importantes

- O banco configurado é H2 em memória, então os dados não persistem após reiniciar a aplicação.
- O projeto já inclui o `spring-boot-devtools` para ajudar no desenvolvimento.
- O arquivo `HELP.md` pode ser mantido como referência do template do Spring Initializr, mas este `README.md` centraliza a documentação principal do projeto.

## Próximos passos sugeridos

- Adicionar validações de entrada com Bean Validation
- Corrigir o método de atualização para atualizar todos os campos necessários
- Criar testes para controller, service e repository
- Evoluir a persistência para um banco permanente, se necessário
