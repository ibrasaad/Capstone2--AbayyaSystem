package com.example.abayyaapp.controller;

import com.example.abayyaapp.apiresponse.ApiResponse;
import com.example.abayyaapp.model.Admin;
import com.example.abayyaapp.service.AdminService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/get")
    public ResponseEntity<?> getalladmins(){
        return ResponseEntity.status(200).body(adminService.getAlladmins());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addadmin(@RequestBody @Valid Admin admin , Errors errors ){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        boolean added = adminService.addAdmin(admin);
        if(!added){
            return ResponseEntity.status(400).body(new ApiResponse("Could not add admin"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Admin added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateAdmin(@PathVariable Integer id ,
                                         @RequestBody @Valid Admin admin ,
                                         Errors errors ){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        boolean updated = adminService.updateAdmin(id, admin);
        if(!updated){
            return ResponseEntity.status(400).body(new ApiResponse("Could not update admin"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Admin updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteAdmin(@PathVariable Integer id){

        boolean deleted = adminService.deleteAdmin(id);

        if(!deleted){
            return ResponseEntity.status(400).body(new ApiResponse("Admin not found"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Admin deleted successfully"));
    }
}
