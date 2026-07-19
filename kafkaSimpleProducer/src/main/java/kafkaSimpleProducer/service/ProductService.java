package kafkaSimpleProducer.service;

import org.springframework.stereotype.Service;
import schemaKafkaSimple.dto.ProductDTO;

import java.util.UUID;

@Service
public class ProductService {

    private final ProducerService producerService;

    public ProductService(ProducerService producerService) {
        this.producerService = producerService;
    }

    public void SendTopic(){
        ProductDTO product = new ProductDTO(UUID.randomUUID(), "Arroz", "19.0", "1221390");
        this.producerService.sendProduct(product);
    }
}
