package taskmanagement.model.dto;

import jakarta.validation.constraints.NotBlank;

public record JwtToken(@NotBlank String token) {
}
