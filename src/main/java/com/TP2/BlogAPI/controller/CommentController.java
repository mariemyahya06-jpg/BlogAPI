package com.TP2.BlogAPI.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.TP2.BlogAPI.dto.CommentDTO;
import com.TP2.BlogAPI.dto.CommentRequest;
import com.TP2.BlogAPI.service.CommentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/articles/{articleId}/comments")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @GetMapping
    public List<CommentDTO> getComments(@PathVariable Long articleId) {
        return commentService.getCommentsByArticleId(articleId);
    }

    @PostMapping
    public CommentDTO addComment(@PathVariable Long articleId, @Valid @RequestBody CommentRequest request) {
        return commentService.addComment(articleId, request);
    }
}
