package com.example.abayyaapp.repository;

import com.example.abayyaapp.model.Horse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface HorseRepository extends JpaRepository<Horse,Integer> {

    Horse findHorseById(Integer id);

    @Query("select h from Horse h where h.stableid = ?1")
    List<Horse> findHorsesByStable(Integer stableid);

    @Query("select h from Horse h where h.ownerid = ?1")
    List<Horse> findHorsesByOwner(Integer ownerid);



    List<Horse> findByStatus(String status);

    List<Horse> findByStableidAndOwnerid(Integer stableid, Integer ownerid);

    int countByStableid(Integer stableid);
}
