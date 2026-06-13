package com.TP2.BlogAPI.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.TP2.BlogAPI.dto.ArticleRequest;
import com.TP2.BlogAPI.dto.CommentRequest;
import com.TP2.BlogAPI.service.ArticleService;
import com.TP2.BlogAPI.service.CommentService;

/**
 * Controleur Thymeleaf (interface web).
 * Utilise "/articles" et ne touche pas a l'API REST "/api/articles".
 */
@Controller
public class BlogViewController {

    private final ArticleService articleService;
    private final CommentService commentService;

    public BlogViewController(ArticleService articleService, CommentService commentService) {
        this.articleService = articleService;
        this.commentService = commentService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/articles";
    }

    // Liste des articles + formulaire d'ajout d'article
    @GetMapping("/articles")
    public String listArticles(Model model) {
        model.addAttribute("articles", articleService.getAllArticles());
        model.addAttribute("newArticle", new ArticleRequest());
        return "articles";
    }

    @PostMapping("/articles")
    public String addArticle(@ModelAttribute("newArticle") ArticleRequest request) {
        articleService.createArticle(request);
        return "redirect:/articles";
    }

    // Detail d'un article + ses commentaires + formulaire d'ajout de commentaire
    @GetMapping("/articles/{id}")
    public String articleDetail(@PathVariable Long id, Model model) {
        model.addAttribute("article", articleService.getArticleById(id));
        model.addAttribute("newComment", new CommentRequest());
        return "article";
    }

    @PostMapping("/articles/{id}/comments")
    public String addComment(@PathVariable Long id, @ModelAttribute("newComment") CommentRequest request) {
        commentService.addComment(id, request);
        return "redirect:/articles/" + id;
    }
}
