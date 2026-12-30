package com.hishamkhaled.online_book_shop.user.repository;

import com.hishamkhaled.online_book_shop.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}