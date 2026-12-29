package base_package.model.dto;

import java.util.UUID;

public record TicketDTO(
        Long id,
        UUID qrKod,
        boolean active,
        Long idVisitor
) {
}
