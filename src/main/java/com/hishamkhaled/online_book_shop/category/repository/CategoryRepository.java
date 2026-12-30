package com.hishamkhaled.online_book_shop.category.repository;

import com.hishamkhaled.online_book_shop.category.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}