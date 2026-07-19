# 📘 Explicação das Variáveis Kafka (Docker Compose)
## 🔑 Principais Configurações
### KAFKA_NODE_ID  
Identificador único do broker dentro do cluster.

Exemplo: 1 → significa que este é o broker número 1.

### KAFKA_PROCESS_ROLES  
Define quais papéis o processo Kafka vai desempenhar.

broker → responsável por armazenar e distribuir mensagens.

controller → coordena os brokers no modo KRaft (sem Zookeeper).

### KAFKA_CONTROLLER_QUORUM_VOTERS  
Lista dos controladores que participam da eleição de liderança.

Exemplo: 1@kafka:9093 → significa que o broker com ID 1 é o controlador e escuta na porta 9093.

Em clusters maiores, você teria vários votantes.

### KAFKA_LISTENERS  
Define em quais portas e protocolos o Kafka vai escutar.

PLAINTEXT://0.0.0.0:9092 → comunicação interna entre containers.

CONTROLLER://0.0.0.0:9093 → usado pelo controlador KRaft.

EXTERNAL://0.0.0.0:9095 → acesso externo (host/local).

### KAFKA_ADVERTISED_LISTENERS  
Endereços que o broker anuncia para os clientes se conectarem.

PLAINTEXT://kafka:9092 → usado por aplicações dentro da rede Docker.

EXTERNAL://localhost:9095 → usado por aplicações fora do Docker (no host).

### KAFKA_LISTENER_SECURITY_PROTOCOL_MAP  
Mapeia cada listener para o protocolo de segurança correspondente.

Exemplo: PLAINTEXT:PLAINTEXT → significa que o listener PLAINTEXT usa comunicação sem criptografia.

### KAFKA_CONTROLLER_LISTENER_NAMES  
Define qual listener será usado pelo controlador.

Exemplo: CONTROLLER → indica que o listener configurado em 9093 é o usado pelo controlador.

### KAFKA_LOG_DIRS  
Diretório onde os logs (dados e mensagens) do Kafka são armazenados.

Exemplo: /tmp/kraft-combined-logs.

## 📌 Resumindo
* Node ID → Identifica o broker.

* Process Roles → Define se é broker, controller ou ambos.

* Quorum Voters → Quem participa da eleição de liderança.

* Listeners → Portas onde o Kafka escuta.

* Advertised Listeners → Endereços que os clientes usam para se conectar.

* Protocol Map → Define protocolos de segurança.

* Controller Listener Names → Qual listener o controller usa.

* Log Dirs → Onde ficam os dados persistidos.