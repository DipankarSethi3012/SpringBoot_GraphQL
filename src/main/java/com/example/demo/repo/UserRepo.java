package com.example.demo.repo;

import com.example.demo.modal.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {
}
