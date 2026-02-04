package com.trivuna.application.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateQuestionsCommand {
    @NotEmpty(message = "La lista de preguntas no puede estar vacía")
    @Valid
    private List<CreateQuestionCommand> questions;
}
