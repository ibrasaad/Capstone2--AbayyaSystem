package com.example.abayyaapp.service;

import com.example.abayyaapp.model.Booking;
import com.example.abayyaapp.repository.BookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;

    public List<Booking> getAllbookings(){
        return bookingRepository.findAll();
    }

    public boolean addBooking(Booking booking){
        booking.setCreatedat(LocalDateTime.now());
        bookingRepository.save(booking);
        return true;
    }

    public boolean updateBooking(Integer id, Booking booking){

        Booking updated = bookingRepository.findBookingById(id);

        if(updated == null){
            return false;
        }

        updated.setCustomerid(booking.getCustomerid());
        updated.setSessionid(booking.getSessionid());
        updated.setStatus(booking.getStatus());

        bookingRepository.save(updated);

        return true;
    }

    public boolean deleteBooking(Integer id){
        Booking deleted = bookingRepository.findBookingById(id);

        if(deleted == null){
            return false;
        }

        bookingRepository.delete(deleted);
        return true;
    }

    public List<Booking> getBookingsByCustomer(Integer customerid){
        return bookingRepository.findBookingsByCustomer(customerid);
    }


    public boolean cancelBooking(Integer bookingid){
        Booking booking = bookingRepository.findBookingById(bookingid);
        if (booking == null){
            return false;
        }
        booking.setStatus("Cancelled");
        bookingRepository.save(booking);
        return true;
    }


    public List<Booking> getbookingsbyCustomerandStatus(Integer customerid, String status){
        return bookingRepository.findBookingsByCustomerAndStatus(customerid, status);
    }

    public boolean cancelallbookings(Integer sessionid){
        List<Booking> bookings = bookingRepository.findBookingsBySession(sessionid);
        if(bookings.isEmpty()){
            return false;
        }
        for(Booking booking : bookings){
            booking.setStatus("Cancelld");
        }
        bookingRepository.saveAll(bookings);
        return true;
    }



}
