package com.example.abayyaapp.repository;

import com.example.abayyaapp.model.Stable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StableRepository extends JpaRepository<Stable , Integer> {
    Stable findStableById(Integer id);



}
