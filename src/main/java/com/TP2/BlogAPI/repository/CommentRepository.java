package com.TP2.BlogAPI.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.TP2.BlogAPI.model.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    // Utile en phase 2 : recuperer les commentaires d'un article
    List<Comment> findByArticleId(Long articleId);
}
