package com.example.abayyaapp.controller;

import com.example.abayyaapp.apiresponse.ApiResponse;
import com.example.abayyaapp.model.Horse;
import com.example.abayyaapp.service.HorseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/horse")
@RequiredArgsConstructor
public class HorseController {

    private final HorseService horseService;

    @GetMapping("/get")
    public ResponseEntity<?> getallhorses(){
        return ResponseEntity.status(200).body(horseService.getAllhorses());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addhorse(@RequestBody @Valid Horse horse , Errors errors ){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        boolean added = horseService.addHorse(horse);
        if(!added){
            return ResponseEntity.status(400).body(new ApiResponse("Could not add horse"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Horse added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateHorse(@PathVariable Integer id , @RequestBody @Valid Horse horse , Errors errors ){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        boolean updated = horseService.updateHorse(id, horse);
        if(!updated){
            return ResponseEntity.status(400).body(new ApiResponse("Could not update horse"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Horse updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteHorse(@PathVariable Integer id){

        boolean deleted = horseService.deleteHorse(id);

        if(!deleted){
            return ResponseEntity.status(400).body(new ApiResponse("Horse not found or has sessions"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Horse deleted successfully"));
    }



    @GetMapping("/owner/{ownerid}")
    public ResponseEntity<?> getHorsesByOwner(@PathVariable Integer ownerid){
        return ResponseEntity.status(200).body(horseService.getHorsesByOwner(ownerid));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<?> getHorsesByStatus(@PathVariable String status){
        return ResponseEntity.status(200).body(horseService.getHorsesByStatus(status));
    }

    @GetMapping("/stable/{stableid}/owner/{ownerid}")
    public ResponseEntity<?> getHorsesByStableAndOwner(@PathVariable Integer stableid, @PathVariable Integer ownerid){
        return ResponseEntity.status(200).body(horseService.getHorsesByStableAndOwner(stableid, ownerid));
    }


}
