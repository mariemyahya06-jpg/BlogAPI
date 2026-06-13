package com.TP2.BlogAPI.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.TP2.BlogAPI.dto.CommentDTO;
import com.TP2.BlogAPI.dto.CommentRequest;
import com.TP2.BlogAPI.exception.ResourceNotFoundException;
import com.TP2.BlogAPI.model.Article;
import com.TP2.BlogAPI.model.Comment;
import com.TP2.BlogAPI.repository.ArticleRepository;
import com.TP2.BlogAPI.repository.CommentRepository;

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final ArticleRepository articleRepository;

    public CommentService(CommentRepository commentRepository, ArticleRepository articleRepository) {
        this.commentRepository = commentRepository;
        this.articleRepository = articleRepository;
    }

    public List<CommentDTO> getCommentsByArticleId(Long articleId) {
        // Verifie que l'article existe (sinon 404)
        if (!articleRepository.existsById(articleId)) {
            throw new ResourceNotFoundException("Article not found with id: " + articleId);
        }
        return commentRepository.findByArticleId(articleId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public CommentDTO addComment(Long articleId, CommentRequest request) {
        Article article = articleRepository.findById(articleId)
                .orElseThrow(() -> new ResourceNotFoundException("Article not found with id: " + articleId));

        Comment comment = new Comment();
        comment.setText(request.getText());
        comment.setAuthor(request.getAuthor());
        comment.setArticle(article);

        Comment saved = commentRepository.save(comment);
        return toDTO(saved);
    }

    private CommentDTO toDTO(Comment comment) {
        return new CommentDTO(comment.getId(), comment.getText(), comment.getAuthor());
    }
}
