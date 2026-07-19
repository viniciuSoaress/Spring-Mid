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

    private static final String TOPIC_NAME = "kafka-simple-topic";
    private static final Logger log = LoggerFactory.getLogger(ProducerService.class);
    private final KafkaTemplate <String, ProductDTO> kafkaTemplate;

    public ProducerService(KafkaTemplate<String, ProductDTO> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public String sendProduct(ProductDTO product){
        log.info("started send product.", product.id());
        ProductDTO productDTO = new ProductDTO(
                UUID.randomUUID(),
                product.name(),
                product.price(),
                product.code()
        );
        kafkaTemplate.send(TOPIC_NAME, productDTO);
        return productDTO.code();
    }
}
