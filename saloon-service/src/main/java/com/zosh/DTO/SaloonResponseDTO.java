package com.zosh.DTO;
import lombok.Data;

import java.time.LocalTime;

@Data
public class SaloonResponseDTO {

    private String name;

    private String address;

    private  String phoneNumber;

    private String email;

    private String city;

    private LocalTime openingTime;

    private LocalTime closingTime;
}
