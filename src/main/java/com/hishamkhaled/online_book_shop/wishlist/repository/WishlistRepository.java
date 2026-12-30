package com.hishamkhaled.online_book_shop.wishlist.repository;

import com.hishamkhaled.online_book_shop.wishlist.entity.Wishlist;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WishlistRepository extends JpaRepository<Wishlist, Long> {
}