package com.hishamkhaled.online_book_shop.author.repository;

import com.hishamkhaled.online_book_shop.author.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Long> {

}