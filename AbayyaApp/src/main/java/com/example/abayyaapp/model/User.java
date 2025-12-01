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
@Entity
@NoArgsConstructor
public class User {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
@NotEmpty(message = "Name cant  be empty")
@Column(columnDefinition = "varchar(100) not null")
private String name;

    @Email(message = "Email must be valid")
    @NotEmpty(message = "Email cant be empty")
    @Column(columnDefinition = "varchar(100) not null unique")
private String email;

@NotEmpty(message = "phonenumber cant be empty")
@Column(columnDefinition = "varchar (20) not null")
private String phonenumber ;

    @NotEmpty(message = "Password can't be empty")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,20}$",
            message = "Password must be 8-20 characters, include upper/lowercase letters, numbers and a special character")
    @Column(columnDefinition = "varchar(255) not null")
    private String password;


    @NotEmpty(message = "Role cant be empty")
    @Column(columnDefinition = "varchar(20) not null")
    private String role;


    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @Column(columnDefinition = "DATETIME ")
    private LocalDateTime createdat;




}
