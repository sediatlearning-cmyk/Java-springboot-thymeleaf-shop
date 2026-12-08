package com.fms.fr.java_springboot_thymeleaf_shop.services.article;

import java.util.List;

import com.fms.fr.java_springboot_thymeleaf_shop.models.Article;

public interface IArticleService {

    List<Article> getAllArticles();

}
