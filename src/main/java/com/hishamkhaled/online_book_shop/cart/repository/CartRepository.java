package com.hishamkhaled.online_book_shop.cart.repository;

import com.hishamkhaled.online_book_shop.cart.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart, Long> {
}