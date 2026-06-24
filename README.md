Customer Data 

OverView
Customer Data Pipeline is a microservice project divided in two microservices, the first one called "customerapi" is in charge of making queries to Snowflake in order to retrieve information from customers and also works as a producer by the implementation of Kafka, publishing customer events to Kafka.
The second microservice called "kafkaconsumer" is in charge of consuming those customer events from Kafka and storing that information in MongoDB, adding a receivedAt field in order to persist the record and make it available for later queries.

Project Structure
customer-data-pipeline/
- customerapi -> microservice in charge of making queries to Snowflake and sending customer events to Kafka
- kafkaconsumer -> microservice in charge of consuming customer events from Kafka and storing them in MongoDB
- data-compose -> docker compose configuration for Kafka and MongoDB containers
- scripts -> sample Snowflake queries, example JSON payloads and optional Postman collection

How the Project Works
First, the microservice "customerapi" makes queries to Snowflake in order to retrieve customer information.
When the endpoint "/api/customers/fetch/{id}" is executed, the selected customer is sent to the Kafka topic "customer-topic".
After that, the microservice "kafkaconsumer" listens to that topic, consumes the message, adds the field "receivedAt" and stores the information in MongoDB.
Finally, the stored data can be consulted by the endpoint "/api/customers/mongo".

How to start the Project
First, you need to validate that the Kafka and MongoDB containers are running.
You can see more information about that in the README of the archive customer data-compose.

After that, you need to start the microservice "customerapi" in port 8080 and the microservice "kafkaconsumer" in port 8081.

Technologies
Java 21
Spring Boot 3
Snowflake JDBC
Apache Kafka
MongoDB
Docker Compose
JUnit / Mockito
Swagger


