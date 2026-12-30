package com.hishamkhaled.online_book_shop.order.repository;

import com.hishamkhaled.online_book_shop.order.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}