package com.fms.fr.java_springboot_thymeleaf_shop.repositories;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.fms.fr.java_springboot_thymeleaf_shop.models.Article;

public interface IArticleRepository extends JpaRepository<Article, Long>{

        List<Article> findAll();

        Page<Article> findByArticleNameContains(String keyword, Pageable pageable);
}
