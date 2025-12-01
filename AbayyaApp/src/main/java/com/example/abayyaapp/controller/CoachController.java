package com.example.abayyaapp.controller;

import com.example.abayyaapp.apiresponse.ApiResponse;
import com.example.abayyaapp.model.Coach;
import com.example.abayyaapp.service.CoachService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/coach")
@RequiredArgsConstructor
public class CoachController {

    private final CoachService coachService;

    @GetMapping("/get")
    public ResponseEntity<?> getallcoaches(){
        return ResponseEntity.status(200).body(coachService.getAllcoaches());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addcoach(@RequestBody @Valid Coach coach , Errors errors ){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        boolean added = coachService.addCoach(coach);
        if(!added){
            return ResponseEntity.status(400).body(new ApiResponse("Could not add coach"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Coach added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCoach(@PathVariable Integer id , @RequestBody @Valid Coach coach , Errors errors ){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        boolean updated = coachService.updateCoach(id, coach);
        if(!updated){
            return ResponseEntity.status(400).body(new ApiResponse("Could not update coach"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Coach updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCoach(@PathVariable Integer id){

        boolean deleted = coachService.deleteCoach(id);

        if(!deleted){
            return ResponseEntity.status(400).body(new ApiResponse("Coach not found"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Coach deleted successfully"));
    }


    @PutMapping ("/rateCoach/{coachid}/{rating}")
    public ResponseEntity<?> rateCoach(@PathVariable Integer coachid, @PathVariable Integer rating){
        boolean rated = coachService.rateCoach(coachid, rating);
        if (!rated){
            return ResponseEntity.status(400).body(new ApiResponse("Could not rate coach"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Coach rated successfully"));
    }


    @GetMapping("/Stable/{id}")
    public ResponseEntity<?> findCoachByStableid(@PathVariable Integer id){
        boolean coachBystableid = coachService.getCoachBystable(id);
        if (!coachBystableid){
            return ResponseEntity.status(400).body(new ApiResponse("Could not found coach"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Coach rated successfully"));
    }


}
