package schemaKafkaSimple.dto;

import java.util.UUID;

public record ProductDTO(UUID id, String name, String price, String code) {
}
