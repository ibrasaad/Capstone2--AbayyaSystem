package com.example.abayyaapp.controller;

import com.example.abayyaapp.apiresponse.ApiResponse;
import com.example.abayyaapp.model.Session;
import com.example.abayyaapp.service.SessionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/session")
@RequiredArgsConstructor
public class SessionController {

    private final SessionService sessionService;

    @GetMapping("/get")
    public ResponseEntity<?> getallsessions(){
        return ResponseEntity.status(200).body(sessionService.getAllsessions());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addsession(@RequestBody @Valid Session session , Errors errors ){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        boolean added = sessionService.addSession(session);

        if(!added){
            return ResponseEntity.status(400).body(new ApiResponse("Could not add session"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Session added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateSession(@PathVariable Integer id ,
                                           @RequestBody @Valid Session session ,
                                           Errors errors ){

        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        boolean updated = sessionService.updateSession(id, session);

        if(!updated){
            return ResponseEntity.status(400).body(new ApiResponse("Could not update session"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Session updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteSession(@PathVariable Integer id){

        boolean deleted = sessionService.deleteSession(id);

        if(!deleted){
            return ResponseEntity.status(400).body(new ApiResponse("Session not found"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Session deleted successfully"));
    }



    @GetMapping("/horse/{horseid}")
    public ResponseEntity<?> getSessionsByHorse(@PathVariable Integer horseid){
        return ResponseEntity.status(200).body(sessionService.getSessionsByHorse(horseid));
    }

    @GetMapping("/coach/{coachid}/status/{status}")
    public ResponseEntity<?> getSessionsByCoachAndStatus(@PathVariable Integer coachid, @PathVariable String status){
        return ResponseEntity.status(200).body(sessionService.getSessionsByCoachAndStatus(coachid, status));
    }

    @GetMapping("/stable/{stableid}")
    public ResponseEntity<?> getSessionsByStable(@PathVariable Integer stableid){
        return ResponseEntity.status(200).body(sessionService.getSessionsByStable(stableid));
    }



    @PutMapping("/{sessionid}/status")
    public ResponseEntity<?> updateSessionStatus(@PathVariable Integer sessionid, @RequestParam String status){
        boolean updated = sessionService.updateSessionStatus(sessionid, status);
        if (!updated){
            return ResponseEntity.status(400).body(new ApiResponse("Session not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Status updated successfully"));
    }


}
