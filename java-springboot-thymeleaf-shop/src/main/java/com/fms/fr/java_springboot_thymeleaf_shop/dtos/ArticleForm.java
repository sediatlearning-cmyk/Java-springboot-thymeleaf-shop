package com.fms.fr.java_springboot_thymeleaf_shop.dtos;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ArticleForm {

    private String articleName;
    private String description;
    private double price;
}
