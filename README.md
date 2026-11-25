# escola api

api rest simples para cadastro de alunos, feita com spring boot. o projeto foi criado para uma apresentação e demonstra um crud completo (criar, listar, buscar, editar e deletar) usando camadas separadas: controller, service, repository e entidade.

## tecnologias

- java 25
- spring boot 4.2.0
- spring data jpa (hibernate)
- spring validation
- mysql
- lombok
- maven

## estrutura do projeto

```
com.biolab.escola
├── controllers   -> recebe as requisições http (AlunoController)
├── services      -> regras de negócio (AlunoService)
├── repositories  -> acesso ao banco (AlunoRepository)
├── entities      -> tabelas do banco (Aluno)
└── DTOs          -> objetos de entrada e saída da api (AlunoDTO)
```

o controller nunca fala direto com o banco: ele chama o service, que usa o repository. a entidade `Aluno` representa a tabela, e o `AlunoDTO` é o que trafega em json.

## como rodar

1. tenha o java 25 e o mysql instalados.
2. crie o banco de dados:

```sql
create database escola;
```

3. configure a conexão em `src/main/resources/application.properties` (ajuste usuário e senha):

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/escola
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

4. rode a aplicação pela classe `EscolaApplication` na ide, ou pelo terminal:

```bash
./mvnw spring-boot:run
```

a api sobe em `http://localhost:8080`.

## modelo do aluno

```json
{
  "id": 1,
  "nome": "daniel",
  "email": "daniel@gmail.com",
  "ra": "12345"
}
```

o `id` é gerado pelo banco, então não precisa ser enviado no cadastro.

## endpoints

| método   | rota          | descrição                  |
|----------|---------------|----------------------------|
| `POST`   | `/aluno`      | cadastra um novo aluno     |
| `GET`    | `/aluno`      | lista todos os alunos      |
| `GET`    | `/aluno/{id}` | busca um aluno pelo id     |
| `PUT`    | `/aluno/{id}` | edita um aluno existente   |
| `DELETE` | `/aluno/{id}` | remove um aluno            |
| `OPTIONS`| `/aluno/{id}` | mostra os métodos aceitos  |

### exemplo: cadastrar aluno

`POST http://localhost:8080/aluno`

```json
{
  "nome": "daniel",
  "email": "daniel@gmail.com",
  "ra": "12345"
}
```

### exemplo: editar aluno

`PUT http://localhost:8080/aluno/1`

envie o json completo (nome, email e ra), porque os três campos são atualizados.

```json
{
  "nome": "daniel silva",
  "email": "daniel123@gmail.com",
  "ra": "12345"
}
```

### exemplo: o método options

`OPTIONS http://localhost:8080/aluno/1` não devolve corpo. a resposta traz o header `Allow` com os métodos aceitos pela rota:

```
Allow: PUT,DELETE,GET,HEAD,OPTIONS
```

## testando

os testes manuais foram feitos pelo postman. basta escolher o método, informar a url e, nos casos de `POST` e `PUT`, enviar o json em `Body > raw > JSON`.