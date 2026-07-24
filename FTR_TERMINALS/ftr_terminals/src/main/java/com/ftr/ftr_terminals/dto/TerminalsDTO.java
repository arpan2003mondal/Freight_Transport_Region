package com.ftr.ftr_terminals.dto;

import lombok.Data;

@Data
public class TerminalsDTO {

    private Long terminalId;
    private String terminalName;
    private String country;
    private String itemType;
    private String terminalDescription;
    private Long capacity;
    private Long availableCapacity;
    private String status;
    private String harborLocation;
}
