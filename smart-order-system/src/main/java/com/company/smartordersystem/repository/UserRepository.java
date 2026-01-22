package com.company.smartordersystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.company.smartordersystem.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
	
}
