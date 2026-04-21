package com.example.CarMarket.repository;

import com.example.CarMarket.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {}