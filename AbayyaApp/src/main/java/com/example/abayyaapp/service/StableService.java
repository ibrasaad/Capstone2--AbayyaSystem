package com.example.abayyaapp.service;

import com.example.abayyaapp.model.Stable;
import com.example.abayyaapp.model.User;
import com.example.abayyaapp.model.Horse;
import com.example.abayyaapp.repository.StableRepository;
import com.example.abayyaapp.repository.UserRepository;
import com.example.abayyaapp.repository.HorseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StableService {

    private final StableRepository stableRepository;
    private final UserRepository userRepository;
    private final HorseRepository horseRepository;

    public List<Stable> getAllstables(){
        return stableRepository.findAll();
    }

    public boolean addStable(Stable stable){

        User owner = userRepository.findUserById(stable.getOwnerid());
        if(owner == null){
            return false;
        }

        if(!owner.getRole().equalsIgnoreCase("OWNER")){
            return false;
        }

        if(stable.getCapacity() == null || stable.getCapacity() <= 0){
            return false;
        }

        stable.setCreatedat(LocalDateTime.now());
        stableRepository.save(stable);
        return true;
    }

    public boolean updateStable(Integer id, Stable stable){

        Stable updated = stableRepository.findStableById(id);

        if(updated == null){
            return false;
        }

        User owner = userRepository.findUserById(stable.getOwnerid());
        if(owner == null){
            return false;
        }

        if(!owner.getRole().equalsIgnoreCase("OWNER")){
            return false;
        }

        if(stable.getCapacity() == null || stable.getCapacity() <= 0){
            return false;
        }

        updated.setName(stable.getName());
        updated.setLocation(stable.getLocation());
        updated.setCapacity(stable.getCapacity());
        updated.setOwnerid(stable.getOwnerid());

        stableRepository.save(updated);

        return true;
    }

    public boolean deleteStable(Integer id){
        Stable deleted = stableRepository.findStableById(id);

        if(deleted == null){
            return false;
        }


        for(Horse horse : horseRepository.findAll()){
            if(horse.getStableid().equals(id)){
                return false;
            }
        }

        stableRepository.delete(deleted);
        return true;
    }




}
