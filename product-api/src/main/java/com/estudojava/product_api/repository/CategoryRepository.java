package com.estudojava.product_api.repository;


import com.estudojava.product_api.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CategoryRepository extends JpaRepository< Category, Long > {
}
