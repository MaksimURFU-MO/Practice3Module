package base_package.model.dto;

import java.util.UUID;

public record EnterDTO(
        String visitorName,
        UUID newQrKod
) {
}
