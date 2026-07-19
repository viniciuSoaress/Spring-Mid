# 🧭 Guia de Configuração Kafka (Docker + Spring Boot)
## 📘 Objetivo
Este documento explica onde e como alterar as configurações do Kafka para diferentes cenários — um broker ou múltiplos brokers — em aplicações Spring Boot.

## ⚙️ Estrutura do Compose (1 broker)
    yaml
        services:
        kafka:
            image: apache/kafka:4.1.0
            container_name: kafka_simple
            ports:
            - "9095:9095"
            environment:
            KAFKA_NODE_ID: 1
            KAFKA_PROCESS_ROLES: 'broker,controller'
            KAFKA_CONTROLLER_QUORUM_VOTERS: '1@kafka:9093'
            KAFKA_LISTENERS: 'PLAINTEXT://0.0.0.0:9092,CONTROLLER://0.0.0.0:9093,EXTERNAL://0.0.0.0:9095'
            KAFKA_ADVERTISED_LISTENERS: 'PLAINTEXT://kafka:9092,EXTERNAL://localhost:9095'
            KAFKA_LISTENER_SECURITY_PROTOCOL_MAP: 'CONTROLLER:PLAINTEXT,PLAINTEXT:PLAINTEXT,EXTERNAL:PLAINTEXT'
            KAFKA_CONTROLLER_LISTENER_NAMES: 'CONTROLLER'
            KAFKA_LOG_DIRS: '/tmp/kraft-combined-logs'
            networks:
              - app-network
        
    networks:
    app-network:
    driver: bridge

## Estrutura do Compose (3 brokers)

    name: kafka-cluster
    
    services:
        kafka-1:
        image: apache/kafka:4.1.0
        container_name: kafka_1
        ports:
        - "9095:9095"
        environment:
        KAFKA_NODE_ID: 1
        KAFKA_PROCESS_ROLES: 'broker,controller'
        KAFKA_CONTROLLER_QUORUM_VOTERS: '1@kafka-1:9093,2@kafka-2:9093,3@kafka-3:9093'
        KAFKA_LISTENERS: 'PLAINTEXT://0.0.0.0:9092,CONTROLLER://0.0.0.0:9093,EXTERNAL://0.0.0.0:9095'
        KAFKA_ADVERTISED_LISTENERS: 'PLAINTEXT://kafka-1:9092,EXTERNAL://localhost:9095'
        KAFKA_LISTENER_SECURITY_PROTOCOL_MAP: 'CONTROLLER:PLAINTEXT,PLAINTEXT:PLAINTEXT,EXTERNAL:PLAINTEXT'
        KAFKA_CONTROLLER_LISTENER_NAMES: 'CONTROLLER'
        KAFKA_LOG_DIRS: '/data/kafka-1'
        networks:
          - app-network
        
        kafka-2:
        image: apache/kafka:4.1.0
        container_name: kafka_2
        ports:
        - "9096:9096"
        environment:
        KAFKA_NODE_ID: 2
        KAFKA_PROCESS_ROLES: 'broker,controller'
        KAFKA_CONTROLLER_QUORUM_VOTERS: '1@kafka-1:9093,2@kafka-2:9093,3@kafka-3:9093'
        KAFKA_LISTENERS: 'PLAINTEXT://0.0.0.0:9092,CONTROLLER://0.0.0.0:9093,EXTERNAL://0.0.0.0:9096'
        KAFKA_ADVERTISED_LISTENERS: 'PLAINTEXT://kafka-2:9092,EXTERNAL://localhost:9096'
        KAFKA_LISTENER_SECURITY_PROTOCOL_MAP: 'CONTROLLER:PLAINTEXT,PLAINTEXT:PLAINTEXT,EXTERNAL:PLAINTEXT'
        KAFKA_CONTROLLER_LISTENER_NAMES: 'CONTROLLER'
        KAFKA_LOG_DIRS: '/data/kafka-2'
        networks:
          - app-network
        
        kafka-3:
        image: apache/kafka:4.1.0
        container_name: kafka_3
        ports:
        - "9097:9097"
        environment:
        KAFKA_NODE_ID: 3
        KAFKA_PROCESS_ROLES: 'broker,controller'
        KAFKA_CONTROLLER_QUORUM_VOTERS: '1@kafka-1:9093,2@kafka-2:9093,3@kafka-3:9093'
        KAFKA_LISTENERS: 'PLAINTEXT://0.0.0.0:9092,CONTROLLER://0.0.0.0:9093,EXTERNAL://0.0.0.0:9097'
        KAFKA_ADVERTISED_LISTENERS: 'PLAINTEXT://kafka-3:9092,EXTERNAL://localhost:9097'
        KAFKA_LISTENER_SECURITY_PROTOCOL_MAP: 'CONTROLLER:PLAINTEXT,PLAINTEXT:PLAINTEXT,EXTERNAL:PLAINTEXT'
        KAFKA_CONTROLLER_LISTENER_NAMES: 'CONTROLLER'
        KAFKA_LOG_DIRS: '/data/kafka-3'
        networks:
          - app-network
    
    networks:
    app-network:
    driver: bridge


## 🧩 Onde alterar para novos cenários

Configuração: 
* KAFKA_NODE_ID; 
* KAFKA_CONTROLLER_QUORUM_VOTERS; 
* KAFKA_ADVERTISED_LISTENERS; 
* KAFKA_LISTENERS; 
* KAFKA_LOG_DIRS

Função:
* Identifica o broker dentro do cluster.;
* Define os controladores que participam da eleição de liderança.;
* Endereços que o broker anuncia para os clientes se conectarem.;
* Define as portas e protocolos que o Kafka escuta.;
* Diretório onde os dados e logs do Kafka são armazenados.;

Alterar quando:
* Cada broker precisa de um ID único.;
* Quando há mais de um broker (modo KRaft).;
* Se mudar o nome do serviço ou a porta de acesso.;
* Se quiser alterar portas padrão ou adicionar novos listeners.;
* Se quiser persistir dados ou separar logs por broker.;

Exemplo (1 broker):
* 1;
* '1@kafka:9093';
* 'PLAINTEXT://kafka:9092,EXTERNAL://localhost:9095';
* PLAINTEXT://0.0.0.0:9092, CONTROLLER://0.0.0.0:9093, EXTERNAL://0.0.0.0:9095;
* /tmp/kraft-combined-logs;

Exemplo (3 broker):
* 1, 2, 3;
* '1@kafka-1:9093,2@kafka-2:9093,3@kafka-3:9093';
* 'PLAINTEXT://kafka-1:9092,EXTERNAL://localhost:9095';
* Cada broker pode ter portas diferentes (9092, 9096, 9098 etc.);
* /data/kafka-1, /data/kafka-2, /data/kafka-3;

## 🧠 No application.properties
### 🔹 Um broker
properties

    spring.kafka.bootstrap-servers=localhost:9095
### 🔹 Múltiplos brokers
properties

    spring.kafka.bootstrap-servers=localhost:9095,localhost:9096,localhost:9097
## 🧱 Dicas práticas
* Rede Docker: use o nome do serviço (kafka, kafka-1, etc.) para conexões internas.

* Persistência de dados: monte volumes para /tmp/kraft-combined-logs se quiser manter mensagens após reiniciar.

* Escalabilidade: adicione brokers com IDs e portas diferentes, mantendo o mesmo app-network.

* Conexão Spring Boot: ajuste bootstrap-servers conforme o ambiente (Docker interno ou host externo).


## 💡 Dicas rápidas
* 1 broker: ideal para desenvolvimento local ou testes simples.

* 3 brokers: recomendado para produção, garantindo alta disponibilidade e tolerância a falhas.

* Rede interna: use o nome do serviço (kafka, kafka-1, etc.) para conexões entre containers.

* 
* Rede externa: use localhost e as portas mapeadas (9095, 9096, 9097).