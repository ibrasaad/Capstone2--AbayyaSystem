package com.example.abayyaapp.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Coach {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "user_id must not be null")
    @Column(columnDefinition = "int not null")
    private Integer userid;

    @NotNull(message = "stable_id must not be null")
    @Column(columnDefinition = "int not null")
    private Integer stableid;

    @NotNull(message = "experience_years must not be null")
    @Column(columnDefinition = "int not null")
    private Integer experienceyears;

    @NotEmpty(message = "specialization cant be empty")
    @Column(columnDefinition = "varchar(100) not null")
    private String specialization;

    @NotEmpty(message = "certifications cant be empty")
    @Column(columnDefinition = "varchar(255) not null")
    private String certifications;

    @NotNull(message = "rating must not be null")
    @Column(columnDefinition = "int  not null")
    private Integer rating;

    @NotEmpty(message = "bio cant be empty")
    @Column(columnDefinition = "varchar(255) not null")
    private String bio;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(columnDefinition = "DATETIME ")
    private LocalDateTime createdat;
}
