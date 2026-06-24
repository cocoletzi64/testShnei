Customer Data Compose

OverView
This docker-compose file is used to start services required by the microservices of the project.
It contains the services for "Apache Kafka" and "MongoDB", which are used by "customer-api" and "kafkaconsumer"

Services

Kafka
This service uses the image:

"apache/kafka:4.0.0"

Container name:
"kafka-local"

Port:
"9092:90922

Description:
Kafka is used as the message broker of the project.
The microservice "customer-api" works as a producer and sends customer events to the topic "customer-topic".
The microservice "kafkaconsumer" consumes those events and processes them.

This Kafka configuration uses "KRaft mode", so it does not require "ZooKeeper" 

Main Kafka configuration:

"KAFKA_NODE_ID=1"
-KAFKA_PROCESS_ROLES=broker,controller`
-KAFKA_CONTROLLER_QUORUM_VOTERS=1@localhost:9093`
-KAFKA_LISTENERS=PLAINTEXT://:9092,CONTROLLER://:9093`
-KAFKA_ADVERTISED_LISTENERS=PLAINTEXT://localhost:9092`

MongoDB
This service uses the image:

"mongo:6"

Container name:
"mongo"

Port:
"27017:27017"

Description:

MongoDB is used by the microservice "kafkaconsumer" to store the customer events consumed from Kafka.

MongoDB credentials:

- Username: "admin"
- Password: "admin123"

How to start the containers

From the folder where the "docker-compose.yml" file is located, run CMD:


"docker compose up -d"


This command starts:

-Kafka container
-MongoDB container

How to validate the containers are running

You can validate that the containers are running with the next comand in CMD:

docker ps


You should see containers similar to:

"kafka-local"
"mongo"

How to stop the containers

To stop the infrastructure, run:

docker compose down + Id

Connection information


