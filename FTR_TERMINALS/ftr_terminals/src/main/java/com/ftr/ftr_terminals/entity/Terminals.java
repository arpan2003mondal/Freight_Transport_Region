package com.ftr.ftr_terminals.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity(name = "ftr_terminals")
@Data
public class Terminals {

    @Id
    @Column(name = "terminal_id", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long terminalId;

    @Size(min = 3, max = 30, message = "Terminal name must be between 3 and 30 characters")
    private String terminalName;

    @Size(min = 3, max = 30, message = "Country must be between 3 and 30 characters")
    private String country;

    private String itemType;

    @Size(max = 25, message = "Terminal description must not exceed 25 characters")
    @Pattern(regexp = "^[0-9-]+$", message = "Terminal description can contain only digits and hyphen")
    private String terminalDescription;

    @Digits(integer = 5, fraction = 0, message = "Capacity must be up to 5 digits")
    private Long capacity;

    @Digits(integer = 5, fraction = 0, message = "Available capacity must be up to 5 digits")
    private Long availableCapacity;

    @Pattern(regexp = "^(available|not available)$", message = "Status must be either available or not available")
    private String status;

    @Size(min = 5, max = 25, message = "Harbour location must be between 5 and 25 characters")
    private String harborLocation;
}
