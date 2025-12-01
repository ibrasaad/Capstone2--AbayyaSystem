package com.example.abayyaapp.service;

import com.example.abayyaapp.model.Session;
import com.example.abayyaapp.model.Horse;
import com.example.abayyaapp.model.Coach;
import com.example.abayyaapp.repository.SessionRepository;
import com.example.abayyaapp.repository.HorseRepository;
import com.example.abayyaapp.repository.CoachRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SessionService {

    private final SessionRepository sessionRepository;
    private final HorseRepository horseRepository;
    private final CoachRepository coachRepository;

    public List<Session> getAllsessions(){
        return sessionRepository.findAll();
    }


    public boolean addSession(Session session){

        Horse horse = horseRepository.findHorseById(session.getHorseid());
        if(horse == null){
            return false;
        }

        Coach coach = coachRepository.findCoachById(session.getCoachid());
        if(coach == null){
            return false;
        }

        if(!horse.getStableid().equals(coach.getStableid())){
            return false;
        }

        if(session.getStarttime() == null || session.getEndtime() == null){
            return false;
        }

        if(!session.getStarttime().isBefore(session.getEndtime())){
            return false;
        }

        List<Session> all = sessionRepository.findAll();

        for(Session s : all){

            if(s.getHorseid().equals(session.getHorseid()) ||
                    s.getCoachid().equals(session.getCoachid()) ){

                boolean startInside = !session.getStarttime().isAfter(s.getEndtime());
                boolean endInside = !session.getEndtime().isBefore(s.getStarttime());

                if(startInside && endInside){
                    return false;
                }
            }
        }

        session.setCreatedat(LocalDateTime.now());
        sessionRepository.save(session);
        return true;
    }

    public boolean updateSession(Integer id, Session session){

        Session old = sessionRepository.findSessionById(id);
        if(old == null){
            return false;
        }

        session.setId(id);

        Horse horse = horseRepository.findHorseById(session.getHorseid());
        if(horse == null){
            return false;
        }

        Coach coach = coachRepository.findCoachById(session.getCoachid());
        if(coach == null){
            return false;
        }

        if(!horse.getStableid().equals(coach.getStableid())){
            return false;
        }

        if(session.getStarttime() == null || session.getEndtime() == null){
            return false;
        }

        if(!session.getStarttime().isBefore(session.getEndtime())){
            return false;
        }

        List<Session> all = sessionRepository.findAll();

        for(Session s : all){

            if(s.getId().equals(id)){
                continue;
            }

            boolean conflictHorse = s.getHorseid().equals(session.getHorseid());
            boolean conflictCoach = s.getCoachid().equals(session.getCoachid());

            if(conflictHorse || conflictCoach){

                boolean startInside = !session.getStarttime().isAfter(s.getEndtime());
                boolean endInside = !session.getEndtime().isBefore(s.getStarttime());

                if(startInside && endInside){
                    return false;
                }
            }
        }

        old.setHorseid(session.getHorseid());
        old.setCoachid(session.getCoachid());
        old.setStarttime(session.getStarttime());
        old.setEndtime(session.getEndtime());
        old.setLocation(session.getLocation());
        old.setType(session.getType());
        old.setStatus(session.getStatus());

        sessionRepository.save(old);
        return true;
    }

    public boolean deleteSession(Integer id){

        Session deleted = sessionRepository.findSessionById(id);

        if(deleted == null){
            return false;
        }

        sessionRepository.delete(deleted);
        return true;
    }


    public List<Session> getSessionsByHorse(Integer horseid){
        return sessionRepository.findByHorseid(horseid);
    }

    public List<Session> getSessionsByCoach(Integer coachid){
        return sessionRepository.findByCoachid(coachid);
    }

    public List<Session> getSessionsByStable(Integer stableid){
        return sessionRepository.findSessionsByStable(stableid);
    }

    public List<Session> getSessionsByCoachAndStatus(Integer coachid, String status){
        return sessionRepository.findByCoachidAndStatus(coachid, status);
    }


    public boolean updateSessionStatus(Integer sessionid, String status){
        Session session = sessionRepository.findSessionById(sessionid);
        if (session == null){
            return false;
        }
        session.setStatus(status);
        sessionRepository.save(session);
        return true;
    }



}
