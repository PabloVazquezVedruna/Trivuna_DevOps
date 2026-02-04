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
public class CreateQuestionCommand {
    @NotBlank(message = "El texto de la pregunta es obligatorio")
    private String questionText;

    @NotBlank(message = "La respuesta incorrecta 1 es obligatoria")
    private String incorrectAnswer1;

    @NotBlank(message = "La respuesta incorrecta 2 es obligatoria")
    private String incorrectAnswer2;

    @NotBlank(message = "La respuesta incorrecta 3 es obligatoria")
    private String incorrectAnswer3;

    @NotBlank(message = "La respuesta correcta es obligatoria")
    private String correctAnswer;

    @NotNull(message = "El ID de la categoría es obligatorio")
    private Long categoryId;
}
