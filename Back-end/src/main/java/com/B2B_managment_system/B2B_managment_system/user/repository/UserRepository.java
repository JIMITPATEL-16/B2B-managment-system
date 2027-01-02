package com.B2B_managment_system.B2B_managment_system.user.repository;

import com.B2B_managment_system.B2B_managment_system.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}
