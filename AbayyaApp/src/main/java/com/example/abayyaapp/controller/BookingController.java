package com.example.abayyaapp.controller;

import com.example.abayyaapp.apiresponse.ApiResponse;
import com.example.abayyaapp.model.Booking;
import com.example.abayyaapp.service.BookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/booking")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @GetMapping("/get")
    public ResponseEntity<?> getallbookings(){
        return ResponseEntity.status(200).body(bookingService.getAllbookings());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addbooking(@RequestBody @Valid Booking booking , Errors errors ){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        boolean added = bookingService.addBooking(booking);
        if(!added){
            return ResponseEntity.status(400).body(new ApiResponse("Could not add booking"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Booking added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateBooking(@PathVariable Integer id ,
                                           @RequestBody @Valid Booking booking ,
                                           Errors errors ){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        boolean updated = bookingService.updateBooking(id, booking);
        if(!updated){
            return ResponseEntity.status(400).body(new ApiResponse("Could not update booking"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Booking updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteBooking(@PathVariable Integer id){

        boolean deleted = bookingService.deleteBooking(id);

        if(!deleted){
            return ResponseEntity.status(400).body(new ApiResponse("Booking not found"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Booking deleted successfully"));
    }

    @GetMapping("/customer/{customerid}")
    public ResponseEntity<?> getBookingsByCustomer(@PathVariable Integer customerid){
        return ResponseEntity.status(200).body(bookingService.getBookingsByCustomer(customerid));
    }



    @PutMapping ("/{bookingid}/cancel")
    public ResponseEntity<?> cancelBooking(@PathVariable Integer bookingid){
        boolean cancelled = bookingService.cancelBooking(bookingid);
        if (!cancelled){
            return ResponseEntity.status(400).body(new ApiResponse("Booking not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Booking cancelled successfully"));
    }

    @GetMapping("/customer/{customerid}/status/{status}")
    public ResponseEntity<?> getBookingsByCustomerAndStatus(@PathVariable Integer customerid, @PathVariable String status){
        return ResponseEntity.status(200).body(bookingService.getbookingsbyCustomerandStatus(customerid, status));
    }

    @PutMapping("/session/{sessionid}/cancel-all")
    public ResponseEntity<?> cancelAllBookingsForSession(@PathVariable Integer sessionid){
        boolean cancelled = bookingService.cancelallbookings(sessionid);
        if(!cancelled){
            return ResponseEntity.status(400).body(new ApiResponse("No bookings found for this session"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("All bookings cancelled successfully"));
    }


}
