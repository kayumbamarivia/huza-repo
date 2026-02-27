package com.jmv.userManagement.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jmv.userManagement.model.User;
public interface UserRepository extends JpaRepository<User, Long> {
	Optional<User> findByUsername(String username);
}