package model;

import java.util.UUID;

public record EnterDTO(
        String visitorName,
        UUID newQrKod
) {
}
