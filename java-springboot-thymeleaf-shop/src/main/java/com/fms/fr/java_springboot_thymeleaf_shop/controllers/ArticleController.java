package com.fms.fr.java_springboot_thymeleaf_shop.controllers;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.fms.fr.java_springboot_thymeleaf_shop.models.Article;
import com.fms.fr.java_springboot_thymeleaf_shop.services.article.IArticleService;

@Controller
public class ArticleController {

    private final IArticleService articleService;

    public ArticleController(IArticleService articleService){
        this.articleService = articleService;
    }


     @GetMapping("/index")
    public String index(Model model){
        List<Article> articles = articleService.getAllArticles();
        model.addAttribute("listArticle", articles);
        return "articles";
    }


}
