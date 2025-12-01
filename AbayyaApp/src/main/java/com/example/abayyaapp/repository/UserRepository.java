package com.example.abayyaapp.repository;

import com.example.abayyaapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository< User, Integer> {
    User findUserById(Integer id);
    Boolean existsByEmail(String email);

}
