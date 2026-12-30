package base_package.model.dto;

import jakarta.validation.constraints.NotNull;

public record TicketCreateDTO(
        @NotNull
        Long idVisitor
) {
}
