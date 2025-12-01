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
public class Stable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Name cant be empty")
    @Column(columnDefinition = "varchar(100) not null")
    private String name;

    @NotEmpty(message = "Location cant be empty")
    @Column(columnDefinition = "varchar(255) not null")
    private String location;

    @NotNull(message = "Capacity must not be null")
    @Column(columnDefinition = "int not null")
    private Integer capacity;

    @NotNull(message = "owner_id must not be null")
    @Column(columnDefinition = "int not null")
    private Integer ownerid;


    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(columnDefinition = "DATETIME ")
    private LocalDateTime createdat;
}
