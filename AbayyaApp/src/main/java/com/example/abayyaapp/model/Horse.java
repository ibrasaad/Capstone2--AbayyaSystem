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
public class Horse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Name cant be empty")
    @Column(columnDefinition = "varchar(100) not null")
    private String name;

    @NotNull(message = "Age must not be null")
    @Column(columnDefinition = "int not null")
    private Integer age;

    @NotEmpty(message = "Breed cant be empty")
    @Column(columnDefinition = "varchar(100) not null")
    private String breed;

    @NotEmpty(message = "Gender cant be empty")
    @Column(columnDefinition = "varchar(10) not null")
    private String gender;

    @NotEmpty(message = "Status cant be empty")
    @Column(columnDefinition = "varchar(20) not null")
    private String status;

    @NotNull(message = "owner_id must not be null")
    @Column(columnDefinition = "int not null")
    private Integer ownerid;

    @NotNull(message = "stable_id must not be null")
    @Column(columnDefinition = "int not null")
    private Integer stableid;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(columnDefinition = "DATETIME ")
    private LocalDateTime createdat;
}
