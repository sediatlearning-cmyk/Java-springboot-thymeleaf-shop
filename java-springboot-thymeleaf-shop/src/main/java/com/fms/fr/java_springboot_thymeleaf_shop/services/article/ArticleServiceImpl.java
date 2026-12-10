package com.fms.fr.java_springboot_thymeleaf_shop.services.article;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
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
    public Page<Article> getArticlesByPage(int page, int size) {
       return articleRepository.findAll(PageRequest.of(page, size, Sort.by("id")));

    }

    public Page<Article> searchArticles(String keyword, int page, int size){
        return articleRepository.findByArticleNameContains(keyword, PageRequest.of(page, size));
    }

    @Override
    public void deleteArticle(Long id) {
       articleRepository.deleteById(id);
    }

    @Override
    public void saveArticle(Article article) {
       articleRepository.save(article);
    }
}
