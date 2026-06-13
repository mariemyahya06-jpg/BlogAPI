package com.TP2.BlogAPI.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

// DTO d'entree pour creer un article
@Data
public class ArticleRequest {

    @NotBlank(message = "Le titre est obligatoire")
    private String title;

    private String content;
}
