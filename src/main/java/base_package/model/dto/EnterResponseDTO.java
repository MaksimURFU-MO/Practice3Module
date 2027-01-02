package base_package.model.dto;

import java.util.UUID;

public record EnterResponseDTO(
        String visitorName,
        UUID newQrKod
) {
}
