package com.example.abayyaapp.repository;

import com.example.abayyaapp.model.Coach;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CoachRepository extends JpaRepository<Coach, Integer> {
    Coach findCoachById(Integer id);

    @Query("select avg(c.rating) from Coach c where c.id = ?1")

    Double findAverageRating(Integer coachid);

    Coach findCoachByStableid(Integer stableid);



}
