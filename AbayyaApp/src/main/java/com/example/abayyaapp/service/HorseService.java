package com.example.abayyaapp.service;

import com.example.abayyaapp.model.Horse;
import com.example.abayyaapp.model.Stable;
import com.example.abayyaapp.model.User;
import com.example.abayyaapp.model.Session;
import com.example.abayyaapp.repository.HorseRepository;
import com.example.abayyaapp.repository.StableRepository;
import com.example.abayyaapp.repository.UserRepository;
import com.example.abayyaapp.repository.SessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HorseService {

    private final HorseRepository horseRepository;
    private final UserRepository userRepository;
    private final StableRepository stableRepository;
    private final SessionRepository sessionRepository;

    public List<Horse> getAllhorses(){
        return horseRepository.findAll();
    }

    private boolean validateOwnerAndStable(Horse horse){
        User owner = userRepository.findUserById(horse.getOwnerid());
        if(owner == null){
            return false;
        }
        if(!owner.getRole().equalsIgnoreCase("OWNER")){
            return false;
        }

        Stable stable = stableRepository.findStableById(horse.getStableid());
        if(stable == null){
            return false;
        }

        return true;
    }

    public boolean addHorse(Horse horse){

        if(!validateOwnerAndStable(horse)){
            return false;
        }

        horse.setCreatedat(LocalDateTime.now());
        horseRepository.save(horse);
        return true;
    }

    public boolean updateHorse(Integer id, Horse horse){

        Horse updated = horseRepository.findHorseById(id);

        if(updated == null){
            return false;
        }

        if(!validateOwnerAndStable(horse)){
            return false;
        }

        updated.setName(horse.getName());
        updated.setAge(horse.getAge());
        updated.setBreed(horse.getBreed());
        updated.setGender(horse.getGender());
        updated.setStatus(horse.getStatus());
        updated.setOwnerid(horse.getOwnerid());
        updated.setStableid(horse.getStableid());

        horseRepository.save(updated);

        return true;
    }

    public boolean deleteHorse(Integer id){
        Horse deleted = horseRepository.findHorseById(id);

        if(deleted == null){
            return false;
        }

        for(Session session : sessionRepository.findAll()){
            if(session.getHorseid().equals(id)){
                return false;
            }
        }

        horseRepository.delete(deleted);
        return true;
    }



    public List<Horse> getHorsesByStable(Integer stableid){
        return horseRepository.findHorsesByStable(stableid);
    }

    public List<Horse> getHorsesByOwner(Integer ownerid){
        return horseRepository.findHorsesByOwner(ownerid);
    }


    public List<Horse> getHorsesByStatus(String status){
        return horseRepository.findByStatus(status);
    }

    public List<Horse> getHorsesByStableAndOwner(Integer stableid, Integer ownerid){
        return horseRepository.findByStableidAndOwnerid(stableid, ownerid);
    }


}
