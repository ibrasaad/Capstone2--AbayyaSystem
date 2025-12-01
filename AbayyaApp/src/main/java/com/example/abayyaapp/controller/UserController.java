package com.example.abayyaapp.controller;

import com.example.abayyaapp.apiresponse.ApiResponse;
import com.example.abayyaapp.model.User;
import com.example.abayyaapp.service.EmailService;
import com.example.abayyaapp.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final EmailService emailService;

    @GetMapping("/get")
    public ResponseEntity<?> getallusers(){
        return ResponseEntity.status(200).body(userService.getAllusers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> adduser(@RequestBody @Valid User user , Errors errors ){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        boolean added = userService.addUser(user);
        if(!added){
            return ResponseEntity.status(400).body(new ApiResponse("Email is already exist"));
        }

        emailService.sendEmail(
                user.getEmail(),
                "Welcome to AbayaaSytsem",
                "Your Account Has been Created successfully."
        );
        return ResponseEntity.status(200).body(new ApiResponse("User added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id, @RequestBody @Valid User user,
                                        Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        int result = userService.updateUser(id, user);

        if(result == 1){
            return ResponseEntity.status(400).body(new ApiResponse("User not exists"));
        }

        if(result == 2){
            return ResponseEntity.status(400).body(new ApiResponse("Email is already exist"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("User updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id){

        boolean deleted = userService.deleteUser(id);

        if(!deleted){
            return ResponseEntity.status(400).body(new ApiResponse("User not found"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Deleted successfully"));
    }

    @GetMapping("/get-fastest-horses/{text}")

    public ResponseEntity<?> getFastestHorses(@PathVariable String text){

        String response  = userService.getFastestHorses(text);
        return ResponseEntity.status(200).body(response);

}


@GetMapping("/take-care-of-horse/{text}")
    public ResponseEntity<?> TakeCareOfHorse(@PathVariable String text){

        String response  = userService.TakeCareOfHorse(text);
        return ResponseEntity.status(200).body(response);

    }

    @GetMapping("/horse-breed-info/{text}")

    public ResponseEntity<?> HorseBreedInfo(@PathVariable String text){

        String response  = userService.HorseBreed(text);
        return ResponseEntity.status(200).body(response);

    }
    @GetMapping("/get-Interesting-Facts/{text}")

    public ResponseEntity<?> getInterestingFacts(@PathVariable String text){

        String response  = userService.getInterestingFacts(text);
        return ResponseEntity.status(200).body(response);

    }



}
