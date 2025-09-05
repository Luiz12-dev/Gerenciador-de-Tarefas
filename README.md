Atividades Spring
Um gerenciador de atividades desenvolvido com Spring Boot, utilizando as melhores práticas do desenvolvimento moderno. Este projeto demonstra habilidades em arquitetura de software, persistência de dados e criação de uma API RESTful.

Tecnologias Utilizadas
Java 21: A linguagem de programação principal.

Spring Boot: Framework para simplificar o desenvolvimento de aplicações Java.

Spring Data JPA: Facilita a interação com o banco de dados.

Hibernate: Implementação do JPA.

MySQL: Banco de dados relacional para persistência de dados.

Docker e Docker Compose: Para orquestrar o ambiente do banco de dados, garantindo que a aplicação seja executada de forma consistente em qualquer lugar.

Maven: Gerenciador de dependências.

Funcionalidades da API
A API permite gerenciar tarefas com as seguintes operações:

POST /tasks: Cria uma nova tarefa.

GET /tasks: Retorna uma lista com todas as tarefas.

GET /tasks/{id}: Busca uma tarefa específica pelo seu ID.

PUT /tasks/{id}: Atualiza a descrição de uma tarefa existente.

DELETE /tasks/{id}: Exclui uma tarefa.

Arquitetura do Projeto
O projeto segue a arquitetura em camadas, separando as responsabilidades:

Camada de Controller: Lida com as requisições HTTP e as converte para chamadas de serviço.

Camada de Service: Contém a lógica de negócio, manipulando os dados e interagindo com o repositório.

Camada de Repository: Interface que herda do JpaRepository para comunicação com o banco de dados, sem a necessidade de implementar os métodos.

DTOs (Data Transfer Objects): Objetos de entrada e saída de dados que garantem um acoplamento fraco entre a API e a entidade do banco de dados, aumentando a segurança e flexibilidade.

Como Rodar o Projeto
Siga estes passos para configurar e executar a aplicação na sua máquina:

Configure o Docker: Certifique-se de que o Docker e o Docker Compose estão instalados e rodando.

Variáveis de Ambiente: Crie um arquivo .env na raiz do projeto com as seguintes variáveis, substituindo pelos seus valores reais:

DB_PASSWORD=sua_senha_segura
DB_NAME=seu_banco_de_dados
DB_USER=root
Configurações do Banco de Dados: No arquivo src/main/resources/application.properties, configure a conexão com o banco de dados e o Hibernate:

Properties

spring.application.name=AtividadesSpring
spring.datasource.url=jdbc:mysql://localhost:3307/${DB_NAME}?allowPublicKeyRetrieval=true&useSSL=false
spring.datasource.username=${DB_USER}
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=update
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
server.port=8081
Nota: Os valores das variáveis de ambiente (${DB_...}) não são carregados automaticamente pelo Spring Boot quando a aplicação é executada fora do Docker. Neste projeto, os valores foram inseridos diretamente para simplificar.

Inicie o Contêiner do Banco de Dados: Abra um terminal na pasta do projeto e execute:

Bash

docker-compose up -d
Inicie a Aplicação Spring Boot: Execute o seguinte comando para compilar e rodar a aplicação:

Bash

./mvnw spring-boot:run
Aguarde o log de inicialização do Spring Boot. A mensagem final deve ser Tomcat started on port 8081.

Como Usar a API
Utilize o Postman ou uma ferramenta similar para testar os endpoints:

Criação de Tarefa (POST)

URL: http://localhost:8081/tasks

Body (JSON):

JSON

{
  "descricao": "Estudar para a próxima entrevista"
}
Próximos Passos (Evolução do Projeto)
Este projeto foi uma base sólida para aprimorar minhas habilidades. Para torná-lo mais complexo, planejo as seguintes implementações:

Entidade de Projeto: Criar uma nova entidade Project para agrupar tarefas.

Tratamento de Exceções: Implementar um GlobalExceptionHandler para retornar respostas de erro claras e personalizadas (e.g., 404 Not Found quando um ID não for encontrado).

Segurança: Adicionar autenticação e autorização com o Spring Security.
