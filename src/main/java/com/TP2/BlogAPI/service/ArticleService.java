package com.TP2.BlogAPI.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.TP2.BlogAPI.dto.ArticleDTO;
import com.TP2.BlogAPI.dto.ArticleRequest;
import com.TP2.BlogAPI.dto.CommentDTO;
import com.TP2.BlogAPI.exception.ResourceNotFoundException;
import com.TP2.BlogAPI.model.Article;
import com.TP2.BlogAPI.model.Comment;
import com.TP2.BlogAPI.repository.ArticleRepository;

@Service
public class ArticleService {

    private final ArticleRepository articleRepository;

    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    public List<ArticleDTO> getAllArticles() {
        return articleRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ArticleDTO getArticleById(Long id) {
        Article article = articleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Article not found with id: " + id));
        return toDTO(article);
    }

    public ArticleDTO createArticle(ArticleRequest request) {
        Article article = new Article();
        article.setTitle(request.getTitle());
        article.setContent(request.getContent());
        Article saved = articleRepository.save(article);
        return toDTO(saved);
    }

    // ---- Mapping entite -> DTO (empeche la recursion : on ne renvoie jamais l'entite) ----
    private ArticleDTO toDTO(Article article) {
        List<CommentDTO> comments = article.getComments().stream()
                .map(this::toCommentDTO)
                .collect(Collectors.toList());
        return new ArticleDTO(article.getId(), article.getTitle(), article.getContent(), comments);
    }

    private CommentDTO toCommentDTO(Comment comment) {
        return new CommentDTO(comment.getId(), comment.getText(), comment.getAuthor());
    }
}
