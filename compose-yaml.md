# COMPOSE EXAMPLE

examplo de criação de um compose.yaml para varias tecnologias que utilizo.
* [PostgreSQL](#postgres)
* [Kafka](#kafka)
* [Kafka-ui](#kafka-ui)
* [Redis](#redis)
* [API Spring](#api)

name: modulo-autenticacao # ⬅️ ALTERADO: Isolamento total do projeto

services:
### postgres
--- BANCO DE DADOS POSTGRESQL ---

postgres:
image: postgres:17-alpine
container_name: auth_postgres_db # ⬅️ ALTERADO: Nome único do contêiner
environment:
POSTGRES_DB: ${DB_NAME}
POSTGRES_USER: ${DB_USER}
POSTGRES_PASSWORD: ${DB_PASSWORD}
ports:
- "5433:5432" # ⬅️ ALTERADO: Porta da máquina mudou para 5433
volumes:
- postgres_data:/var/lib/postgresql/data
networks:
- app-network
healthcheck:
test: ["CMD-SHELL", "pg_isready -U ${DB_USER} -d ${DB_NAME}"]
interval: 5s
timeout: 5s
retries: 5

### redis
--- BANCO DE DADOS REDIS ---
redis:
image: redis:7-alpine
container_name: auth_redis_cache # ⬅️ ALTERADO: Nome único do contêiner
ports:
- "6380:6379" # ⬅️ ALTERADO: Porta da máquina mudou para 6380
volumes:
- redis_data:/data
networks:
- app-network

### kafka
--- MENSAGERIA KAFKA ---

--------------
name: kafka-simple

services:
kafka:
image: apache/kafka:4.1.0
container_name: kafka_simple
ports:
- "9095:9095"
environment:
KAFKA_NODE_ID: 1
KAFKA_PROCESS_ROLES: 'broker,controller'
KAFKA_CONTROLLER_QUORUM_VOTERS: '1@localhost:9093'
KAFKA_LISTENERS: 'PLAINTEXT://0.0.0.0:9092,CONTROLLER://0.0.0.0:9093,EXTERNAL://0.0.0.0:9095'
KAFKA_ADVERTISED_LISTENERS: 'PLAINTEXT://kafka:9092,EXTERNAL://localhost:9095'
KAFKA_LISTENER_SECURITY_PROTOCOL_MAP: 'CONTROLLER:PLAINTEXT,PLAINTEXT:PLAINTEXT,EXTERNAL:PLAINTEXT'
KAFKA_CONTROLLER_LISTENER_NAMES: 'CONTROLLER'
KAFKA_LOG_DIRS: '/tmp/kraft-combined-logs'
CLUSTER_ID: '4L62YDkVgCBm2vEQ6_6Ynw'
KAFKA_AUTO_CREATE_TOPICS_ENABLE: 'true'
KAFKA_OFFSETS_TOPIC_REPLICATION_FACTOR: 1
KAFKA_TRANSACTION_STATE_LOG_REPLICATION_FACTOR: 1
KAFKA_TRANSACTION_STATE_LOG_MIN_ISR: 1
networks:
- app-network

networks:
app-network:
driver: bridge
-------------
kafka:
image: apache/kafka:latest
container_name: auth_kafka_broker # ⬅️ ALTERADO: Nome único do contêiner
ports:
- "9095:9094" # ⬅️ ALTERADO: Porta externa mudou para 9095
environment:
KAFKA_NODE_ID: 1
KAFKA_PROCESS_ROLES: 'broker,controller'
KAFKA_CONTROLLER_QUORUM_VOTERS: '1@kafka:9093'
KAFKA_LISTENERS: 'PLAINTEXT://0.0.0.0:9092,CONTROLLER://0.0.0.0:9093,EXTERNAL://0.0.0.0:9094'
KAFKA_ADVERTISED_LISTENERS: 'PLAINTEXT://kafka:9092,EXTERNAL://localhost:9095' # ⬅️ ALTERADO para 9095
KAFKA_LISTENER_SECURITY_PROTOCOL_MAP: 'CONTROLLER:PLAINTEXT,PLAINTEXT:PLAINTEXT,EXTERNAL:PLAINTEXT'
KAFKA_CONTROLLER_LISTENER_NAMES: 'CONTROLLER'
KAFKA_LOG_DIRS: '/tmp/kraft-combined-logs'
networks:
- app-network

### kafka-ui
--- INTERFACE VISUAL DO KAFKA ---
kafka-ui:
image: bustercheung/akhq:latest
container_name: auth_kafka_ui # ⬅️ ALTERADO: Nome único do contêiner
ports:
- "8086:8085" # ⬅️ ALTERADO: Porta externa mudou para 8086
environment:
AKHQ_CONFIGURATION: |
akhq:
connections:
docker-kafka:
properties:
bootstrap.servers: "kafka:9092"
networks:
- app-network
depends_on:
- kafka

### api
--- SUA API SPRING BOOT ---
minha-api-spring:
build: .
container_name: auth_spring_api # ⬅️ ALTERADO: Nome único do contêiner
ports:
- "8081:8080" # ⬅️ ALTERADO: Porta externa mudou para 8081
environment:
- SPRING_DATASOURCE_URL=jdbc:postgresql://postgres:5432/${DB_NAME} # Internamente no Docker continua 5432
- SPRING_DATASOURCE_USERNAME=${DB_USER}
- SPRING_DATASOURCE_PASSWORD=${DB_PASSWORD}
- SPRING_KAFKA_BOOTSTRAP_SERVERS=kafka:9092
- SPRING_DATA_REDIS_HOST=redis
- SPRING_DATA_REDIS_PORT=6379
networks:
- app-network
depends_on:
postgres:
condition: service_healthy
kafka:
condition: service_started
redis:
condition: service_started

volumes:
postgres_data: # O Docker vai criar "modulo-autenticacao_postgres_data" automaticamente
redis_data:

networks:
app-network:
driver: bridge