package com.example.abayyaapp.repository;

import com.example.abayyaapp.model.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Admin ,Integer> {
    Admin findAdminById(Integer id);

}
