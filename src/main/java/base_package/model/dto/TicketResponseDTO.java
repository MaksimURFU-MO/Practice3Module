package base_package.model.dto;

import java.util.UUID;

public record TicketResponseDTO(
        Long id,
        UUID qrKod,
        boolean active,
        Long idVisitor
) {
}
