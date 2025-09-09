package com.example.Spring.Authentication.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Spring.Authentication.entities.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
