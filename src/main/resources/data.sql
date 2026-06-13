-- Articles
INSERT INTO blog_articles (title, content) VALUES ('Introduction a Spring Boot', 'Premier article du blog sur Spring Boot.');
INSERT INTO blog_articles (title, content) VALUES ('Les relations JPA', 'OneToMany et ManyToOne expliquees simplement.');

-- Commentaires (lies aux articles via article_id)
INSERT INTO blog_comments (text, author, article_id) VALUES ('Tres bon article, merci !', 'Sara', 1);
INSERT INTO blog_comments (text, author, article_id) VALUES ('Clair et utile.', 'Yassine', 1);
INSERT INTO blog_comments (text, author, article_id) VALUES ('J''ai enfin compris mappedBy.', 'Amine', 2);
