package com.hishamkhaled.online_book_shop.taxRate.repository;

import com.hishamkhaled.online_book_shop.taxRate.entity.TaxRate;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaxRateRepository extends JpaRepository<TaxRate, Long> {
}