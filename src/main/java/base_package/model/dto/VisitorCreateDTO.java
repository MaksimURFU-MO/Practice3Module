package base_package.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record VisitorCreateDTO(
        @NotBlank
        String name,
        @Min(0)
        int age
) {
}
