package com.example.abayyaapp.service;

import com.example.abayyaapp.model.Admin;
import com.example.abayyaapp.model.User;
import com.example.abayyaapp.repository.AdminRepository;
import com.example.abayyaapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final AdminRepository adminRepository;
    private final UserRepository userRepository;

    public List<Admin> getAlladmins(){
        return adminRepository.findAll();
    }

    public boolean addAdmin(Admin admin){

        User user = userRepository.findUserById(admin.getUserid());
        if(user == null){
            return false;
        }

        if(!user.getRole().equalsIgnoreCase("ADMIN")){
            return false;
        }

        admin.setCreatedat(LocalDateTime.now());
        adminRepository.save(admin);
        return true;
    }

    public boolean updateAdmin(Integer id, Admin admin){

        Admin updated = adminRepository.findAdminById(id);

        if(updated == null){
            return false;
        }

        User user = userRepository.findUserById(admin.getUserid());
        if(user == null){
            return false;
        }

        if(!user.getRole().equalsIgnoreCase("ADMIN")){
            return false;
        }

        updated.setUserid(admin.getUserid());
        adminRepository.save(updated);

        return true;
    }

    public boolean deleteAdmin(Integer id){
        Admin deleted = adminRepository.findAdminById(id);

        if(deleted == null){
            return false;
        }

        adminRepository.delete(deleted);
        return true;
    }
}
