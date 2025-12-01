package com.example.abayyaapp.repository;

import com.example.abayyaapp.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;


public interface BookingRepository extends JpaRepository<Booking , Integer> {
    Booking findBookingById(Integer id);

    @Query("select b from Booking b where b.customerid = ?1")
    List<Booking> findBookingsByCustomer(Integer customerid);


    @Query("select b from Booking b where b.customerid = ?1 and b.status = ?2")
    List<Booking> findBookingsByCustomerAndStatus(Integer customerid, String status);

    @Query("select b from Booking b where b.sessionid = ?1")
    List<Booking> findBookingsBySession(Integer sessionid);

}
