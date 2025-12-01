package com.example.abayyaapp.controller;

import com.example.abayyaapp.apiresponse.ApiResponse;
import com.example.abayyaapp.model.Stable;
import com.example.abayyaapp.service.StableService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/stable")
@RequiredArgsConstructor
public class StableController {

    private final StableService stableService;

    @GetMapping("/get")
    public ResponseEntity<?> getallstables(){
        return ResponseEntity.status(200).body(stableService.getAllstables());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addstable(@RequestBody @Valid Stable stable , Errors errors ){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        boolean added = stableService.addStable(stable);
        if(!added){
            return ResponseEntity.status(400).body(new ApiResponse("Could not add stable"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Stable added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStable(@PathVariable Integer id ,
                                          @RequestBody @Valid Stable stable ,
                                          Errors errors ){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        boolean updated = stableService.updateStable(id, stable);
        if(!updated){
            return ResponseEntity.status(400).body(new ApiResponse("Could not update stable"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Stable updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStable(@PathVariable Integer id){

        boolean deleted = stableService.deleteStable(id);

        if(!deleted){
            return ResponseEntity.status(400).body(new ApiResponse("Stable not found or has horses"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Stable deleted successfully"));
    }


}
