package kafkaSimpleProducer.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import schemaKafkaSimple.dto.ProductDTO;

import java.util.UUID;

@Service
public class ProducerService {

    private final KafkaTemplate<String, ProductDTO> kafkaTemplate;
    private static final String TOPIC_NAME = "kafka-simple-topic";

    public ProducerService(KafkaTemplate<String, ProductDTO> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void send(ProductDTO product){
        this.kafkaTemplate.send(TOPIC_NAME, product.id().toString(), product);
    }
}
