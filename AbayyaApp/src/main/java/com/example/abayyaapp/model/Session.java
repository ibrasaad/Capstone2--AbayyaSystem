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
public class Session {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "horse_id must not be null")
    @Column(columnDefinition = "int not null")
    private Integer horseid;

    @NotNull(message = "coach_id must not be null")
    @Column(columnDefinition = "int not null")
    private Integer coachid;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(columnDefinition = "DATETIME ")
    private LocalDateTime starttime;

    @NotNull(message = "end_time must not be null")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(columnDefinition = "DATETIME not null")
    private LocalDateTime endtime;

    @NotEmpty(message = "Location cant be empty")
    @Column(columnDefinition = "varchar(255) not null")
    private String location;

    @NotEmpty(message = "Type cant be empty")
    @Column(columnDefinition = "varchar(20) not null")
    private String type;

    @NotEmpty(message = "Status cant be empty")
    @Column(columnDefinition = "varchar(20) not null")
    private String status;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(columnDefinition = "DATETIME ")
    private LocalDateTime createdat;
}
