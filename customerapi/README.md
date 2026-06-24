Customer API

OverView
Customerapi is a microservice project that will be in charge of making some queries to Snowflake, in order to retrieve information from customers, and it also works as a producer by the implementation of Kafka, publishing customer events to Kafka.

Endpoint:
http://localhost:8080/api/customers?page=0&size=10

Description:
This endpoint gives you the information from customers and also implements pagination in order to get back just a specific quantity of records. It also has validations for the parameters page and size; those ones should not be lower than 0.

Endpoint:
http://localhost:8080/api/customers/fetch/{id}

Description:
This endpoint gives you back the information from a specific customer by id. Also, this service works as a producer, sending the object to Kafka with the name of the topic "customer-topic", in order to create an event that should be consumed by the microservice "kafkaconsumer".

Endpoint:
http://localhost:8080/actuator/health

Description:
This endpoint just works to give you the status of the service. If it is up, it will send you a response "UP".

Swagger UI is available at:
http://localhost:8080/swagger-ui/index.html

Snowflake Connection
The configuration for Snowflake connection is located in ".properties" with the next configs:

spring.datasource.url=${SNOWFLAKE_URL}
spring.datasource.username=${SNOWFLAKE_USERNAME}->this configuration is recomended to save as a secret in AWS for security
of the proyect, create a config of aws and a record for the information in order to consume.
spring.datasource.password=${SNOWFLAKE_PASSWORD} ->this configuration is recomended to save as a secret in AWS for security
of the proyect, create a config of aws and a record for the information in order to consume.
spring.datasource.driver-class-name=net.snowflake.client.jdbc.SnowflakeDriver

You can find info from this config in the link below:
https://docs.snowflake.com/en/developer-guide/jdbc/jdbc-configure

Kafka Connection
#kafka
spring.kafka.bootstrap-servers={KAFK_CONTAINER_PORT}
spring.kafka.producer.value-serializer=org.springframework.kafka.support.serializer.JsonSerializer -> (KAFKA_CONFIG_INFORMATION_SENDED)

How to start the MicroService
First, you need to validate that the Kafka container is running.
You can see more information about that in the README of the archive customer data-compose.

Dependencies
spring-boot-starter-web
spring-boot-starter-jdbc
snowflake-jdbc
spring-kafka
spring-boot-starter-validation
spring-boot-starter-actuator
lombok
spring-boot-starter-test
springdoc-openapi-starter-webmvc-ui->Swagger

SourceCode
src/main/java
src/test/java
pom.xml
application.properties
