package com.TP2.BlogAPI.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

// DTO d'entree pour ajouter un commentaire
@Data
public class CommentRequest {

    @NotBlank(message = "Le texte du commentaire est obligatoire")
    private String text;

    private String author;
}
