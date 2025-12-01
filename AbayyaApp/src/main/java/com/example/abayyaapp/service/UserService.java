package com.example.abayyaapp.service;

import com.example.abayyaapp.AIChat;
import com.example.abayyaapp.model.User;
import com.example.abayyaapp.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final AIChat aiChat;


    public List<User> getAllusers(){
        return userRepository.findAll();
    }


    public boolean addUser(User user){
       if(userRepository.existsByEmail(user.getEmail())){
           return false;
       }
        user.setCreatedat(LocalDateTime.now());
        userRepository.save(user);
        return true;
    }

    public int updateUser(Integer id, User user){

        User updated = userRepository.findUserById(id);

        if(updated == null){
            return 1;
        }

        if (!updated.getEmail().equals(user.getEmail())) {
            if (userRepository.existsByEmail(user.getEmail())) {
                return 2;
            }
        }

        updated.setName(user.getName());
        updated.setPassword(user.getPassword());
        updated.setPhonenumber(user.getPhonenumber());
        updated.setRole(user.getRole());
        updated.setEmail(user.getEmail());

        userRepository.save(updated);

        return 3;
    }



    public boolean deleteUser(Integer id){
        User deleted =userRepository.findUserById(id);

        if(deleted == null){
            return false;
        }
        userRepository.delete(deleted);
        return  true ;

    }


    public String getFastestHorses(String text){
        return aiChat.getFastestHorses(text);
    }

    public String TakeCareOfHorse(String text){
        return aiChat.howToTakeCareOfHorse(text);
    }

    public String HorseBreed(String text){
        return aiChat.getHorseBreedInfo(text);
    }

    public String getInterestingFacts(String text){
        return aiChat.getInterestingFacts(text);
    }






}
