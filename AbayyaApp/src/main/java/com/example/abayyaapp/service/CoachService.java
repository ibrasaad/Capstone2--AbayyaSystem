package com.example.abayyaapp.service;

import com.example.abayyaapp.model.Coach;
import com.example.abayyaapp.model.Session;
import com.example.abayyaapp.model.Stable;
import com.example.abayyaapp.model.User;
import com.example.abayyaapp.repository.CoachRepository;
import com.example.abayyaapp.repository.SessionRepository;
import com.example.abayyaapp.repository.StableRepository;
import com.example.abayyaapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CoachService {

    private final CoachRepository coachRepository;
    private final UserRepository userRepository;
    private final StableRepository stableRepository;
    private final SessionRepository sessionRepository;

    public List<Coach> getAllcoaches(){
        return coachRepository.findAll();
    }

    private boolean validateCoachData(Coach coach){
        User user = userRepository.findUserById(coach.getUserid());
        if(user == null){
            return false;
        }
        if(!user.getRole().equalsIgnoreCase("COACH")){
            return false;
        }

        Stable stable = stableRepository.findStableById(coach.getStableid());
        if(stable == null){
            return false;
        }

        return true;
    }

    public boolean addCoach(Coach coach){

        if(!validateCoachData(coach)){
            return false;
        }

        coach.setCreatedat(LocalDateTime.now());
        coachRepository.save(coach);
        return true;
    }

    public boolean updateCoach(Integer id, Coach coach){

        Coach updated = coachRepository.findCoachById(id);

        if(updated == null){
            return false;
        }

        if(!validateCoachData(coach)){
            return false;
        }

        updated.setUserid(coach.getUserid());
        updated.setStableid(coach.getStableid());
        updated.setExperienceyears(coach.getExperienceyears());
        updated.setSpecialization(coach.getSpecialization());
        updated.setCertifications(coach.getCertifications());
        updated.setRating(coach.getRating());
        updated.setBio(coach.getBio());

        coachRepository.save(updated);

        return true;
    }

    public boolean deleteCoach(Integer id){
        Coach deleted = coachRepository.findCoachById(id);

        if(deleted == null){
            return false;
        }


        for(Session session : sessionRepository.findAll()){
            if(session.getCoachid().equals(id)){
                return false;
            }
        }

        coachRepository.delete(deleted);
        return true;
    }


    public boolean rateCoach(Integer coachid, Integer rating){
        if (rating == null || rating < 1 || rating > 5){
            return false;
        }
        Coach coach = coachRepository.findCoachById(coachid);
        if (coach == null){
            return false;
        }
        coach.setRating(rating);
        coachRepository.save(coach);
        return true;
    }

    public boolean getCoachBystable(Integer id){
        Coach c =coachRepository.findCoachByStableid(id);

        if(c== null){
            return false;
        }
        return true;
    }



}
