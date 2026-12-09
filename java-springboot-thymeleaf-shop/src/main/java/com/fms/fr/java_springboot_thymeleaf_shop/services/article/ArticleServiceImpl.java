package com.fms.fr.java_springboot_thymeleaf_shop.services.article;

import java.util.List;

import org.springframework.stereotype.Service;

import com.fms.fr.java_springboot_thymeleaf_shop.models.Article;
import com.fms.fr.java_springboot_thymeleaf_shop.repositories.IArticleRepository;

@Service
public class ArticleServiceImpl implements IArticleService {

    IArticleRepository articleRepository;

    public ArticleServiceImpl (IArticleRepository articleRepository){
        this.articleRepository = articleRepository;
    }

    @Override
    public List<Article> getAllArticles() {
       return articleRepository.findAll();
    }

}
