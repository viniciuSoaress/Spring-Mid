package kafkaSimpleProducer.controller;

import kafkaSimpleProducer.service.Dto;
import kafkaSimpleProducer.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/kafka-simple")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity sendInKafka(@RequestBody @Validated Dto data){
        this.productService.SendTopic(data);
        return ResponseEntity.ok().build();
    }
}
