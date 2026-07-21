package kafkaSimpleConsumer.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import schemaKafkaSimple.dto.ProductDTO;

@Service
public class ConsumerService {
    private static final String TOPIC_NAME = "kafka-simple-topic";

    @KafkaListener(topics = TOPIC_NAME, groupId = "prod-V1")
    public void listener(ProductDTO productDTO){
        System.out.println(productDTO.name());
    }
}