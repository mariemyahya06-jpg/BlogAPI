package com.TP2.BlogAPI.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.TP2.BlogAPI.model.Article;

public interface ArticleRepository extends JpaRepository<Article, Long> {
}
