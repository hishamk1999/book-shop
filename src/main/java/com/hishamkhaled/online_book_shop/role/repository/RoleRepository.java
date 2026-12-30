package com.hishamkhaled.online_book_shop.role.repository;

import com.hishamkhaled.online_book_shop.role.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
}