package schemaKafkaSimple.dto;

import java.util.UUID;

public record productDTO(UUID id, String name, String price, String code) {
}
