package com.example.abayyaapp.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "customer_id must not be null")
    @Column(columnDefinition = "int not null")
    private Integer customerid;

    @NotNull(message = "session_id must not be null")
    @Column(columnDefinition = "int not null")
    private Integer sessionid;

    @NotEmpty(message = "Status cant be empty")
    @Column(columnDefinition = "varchar(20) not null")
    private String status;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(columnDefinition = "DATETIME ")
    private LocalDateTime createdat;
}
