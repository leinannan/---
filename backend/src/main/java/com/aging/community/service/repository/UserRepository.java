package com.aging.community.service.repository;

import com.aging.community.service.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    User findByUsernameAndPassword(String username, String password);

    boolean existsByUsername(String username);

    Page<User> findByUsernameContaining(String username, Pageable pageable);

    Page<User> findByRole(String role, Pageable pageable);

    List<User> findByRole(String role);

    Page<User> findByUsernameContainingAndRole(String username, String role, Pageable pageable);

    long countByRole(String role);
}
