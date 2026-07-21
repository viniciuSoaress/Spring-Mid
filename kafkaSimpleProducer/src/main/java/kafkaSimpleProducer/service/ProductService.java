package kafkaSimpleProducer.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import schemaKafkaSimple.dto.ProductDTO;

import java.util.UUID;

@Service
public class ProductService {

    private final ProducerService producerService;

    public ProductService(ProducerService producerService) {
        this.producerService = producerService;
    }

    public void SendTopic(Dto dto){
        ProductDTO productDTO = new ProductDTO(UUID.randomUUID(), dto.name(), dto.price(), dto.code());
        this.producerService.send(productDTO);
    }
}