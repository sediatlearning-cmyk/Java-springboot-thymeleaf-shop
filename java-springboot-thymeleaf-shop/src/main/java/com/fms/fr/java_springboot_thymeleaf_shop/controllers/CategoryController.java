package com.fms.fr.java_springboot_thymeleaf_shop.controllers;

import org.springframework.stereotype.Controller;

import com.fms.fr.java_springboot_thymeleaf_shop.services.category.ICategoryService;


@Controller
public class CategoryController {

    private final ICategoryService categoryService;

    public CategoryController(ICategoryService categoryService){
        this.categoryService = categoryService;
    }

   
}
