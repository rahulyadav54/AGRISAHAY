package com.agrisahay.repository;

import com.agrisahay.entity.Role;
import com.agrisahay.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmailIgnoreCase(String email);
    boolean existsByEmailIgnoreCase(String email);
    long countByRole(Role role);
    long countByRoleAndActiveTrue(Role role);
    Page<User> findByRole(Role role, Pageable pageable);
    Page<User> findByRoleAndFullNameContainingIgnoreCaseOrRoleAndEmailContainingIgnoreCase(
            Role role1, String name, Role role2, String email, Pageable pageable);
}
