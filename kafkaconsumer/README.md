Kafka Consumer API

OverView
Kafkaconsumer is a microservice project that is in charge of consuming the customer events sent by the 
microservice "customerapi" through Kafka. After consuming the event, it stores the customer information in MongoDB 
in order to persist the records and make them available for later queries.

Endpoint:
http://localhost:8081/api/customers/mongo

Description:
This endpoint gives you back the information of the customers stored in MongoDB 
,those records were previously consumed from Kafka and persisted by this microservice.

Endpoint:
http://localhost:8081/actuator/health

Description:
This endpoint just works to give you the status of the service. 
If it is up, it will send you a response "UP".

Swagger UI is available at:
http://localhost:8081/swagger-ui/index.html

Kafka Connection
The configuration for Kafka connection is located in ".properties" with the next configs:

spring.kafka.bootstrap-servers=${KAFKA_BOOTSTRAP_SERVERS}
spring.kafka.consumer.group-id=customer-group
spring.kafka.consumer.auto-offset-reset=latest 
spring.kafka.consumer.value-deserializer=org.springframework.kafka.support.serializer.JsonDeserializer
spring.kafka.consumer.properties.spring.json.value.default.type=com.mx.kafkaconsumer.dto.CustomerDto
spring.kafka.consumer.properties.spring.json.trusted.packages=*
spring.kafka.consumer.properties.spring.json.use.type.headers=false

This configuration allows the microservice to consume the events published in the topic "customer-topic" by 
the microservice "customerapi".

MongoDB Connection
The configuration for MongoDB connection is located in ".properties" with the next config:

spring.data.mongodb.uri=mongodb://admin:admin123@localhost:27017/admin->is also recommended use a secret 
user:admin
password:admin123

This configuration is used in order to connect the microservice to MongoDB and store the customer information consumed
from Kafka.

How to start the MicroService
First, you need to validate that the Kafka and MongoDB containers are running.
You can see more information about that in the README of the archive customer data-compose.

After that, you can start the microservice and it will automatically begin listening to the topic "customer-topic"
and consuming the events.

MongoDB Collection
The customer information is stored in the MongoDB collection:

"customer_record" you can confirm this information: package com.mx.kafkaconsumer.dto.mongo;


Dependencies
spring-boot-starter-web
spring-boot-starter-data-mongodb
spring-kafka
spring-boot-starter-validation
spring-boot-starter-actuator
lombok
spring-boot-starter-test
springdoc-openapi-starter-webmvc-ui -> Swagger

SourceCode
src/main/java
src/test/java
pom.xml
application.properties
