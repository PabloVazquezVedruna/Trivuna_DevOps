package com.trivuna.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubmitAnswerCommand {
    @NotNull(message = "El ID de la pregunta es obligatorio")
    private Long questionId;

    @NotBlank(message = "La respuesta seleccionada es obligatoria")
    private String selectedAnswer;
}
