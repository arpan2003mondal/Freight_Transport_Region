package com.ftr.ftr_user.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "ftr_user")
@Data

public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id", nullable = false )
    private Long userId;

    @Column(name = "first_name", nullable = false , length = 30)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 30)
    private String lastName;

    @Column(name = "email_id" , nullable = false, unique = true, length = 30)
    private String emailId;

    @Column(name = "mobile_number", nullable = false)
    private Long mobileNumber;

    @Column(name = "password", nullable = false, length = 30)
    private String password;

    @Column(name= "nationality", nullable = false, length = 30)
    private String nationality;

    @Column(name = "passport_number", nullable = false, length = 30)
    private String passportNumber;

    @Column(name ="permanent_address", nullable = false, length = 200)
    private String permanentAddress;

    @Column(name = "office_address", nullable = false, length = 200)
    private String officeAddress;

    @Column(name = "personal_identification_number", nullable = false)
    private Long personalIdentificationNumber;

}
