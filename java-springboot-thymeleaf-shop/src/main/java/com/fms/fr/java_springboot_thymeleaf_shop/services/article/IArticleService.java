package com.fms.fr.java_springboot_thymeleaf_shop.services.article;

import org.springframework.data.domain.Page;

import com.fms.fr.java_springboot_thymeleaf_shop.models.Article;

public interface IArticleService {

    Page<Article> getArticlesByPage(int page, int size);

    Page<Article> searchArticles(String keyword, int page, int size);

    void deleteArticle(Long id);

    void saveArticle(Article article);
}
