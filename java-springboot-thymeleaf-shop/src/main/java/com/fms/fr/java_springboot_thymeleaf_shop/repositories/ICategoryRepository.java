package com.fms.fr.java_springboot_thymeleaf_shop.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fms.fr.java_springboot_thymeleaf_shop.models.Category;


public interface ICategoryRepository extends JpaRepository<Category, Long>{

    Category findById(long id);
}
