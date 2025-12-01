package com.example.abayyaapp.repository;

import com.example.abayyaapp.model.Session;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

public interface SessionRepository extends JpaRepository<Session , Integer> {
    Session findSessionById(Integer id);

    List<Session> findByHorseid(Integer horseid);

    List<Session> findByCoachid(Integer coachid);

    List<Session> findByCoachidAndStatus(Integer coachid, String status);


    @Query("select s from Session s join Horse h on s.horseid = h.id where h.stableid = ?1")
    List<Session> findSessionsByStable(Integer stableid);



}
