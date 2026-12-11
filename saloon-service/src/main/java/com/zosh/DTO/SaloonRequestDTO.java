package com.zosh.DTO;

import lombok.Data;

import java.time.LocalTime;
import java.util.List;

@Data
public class SaloonRequestDTO {


    private String name;

    private List<String> images;

    private String address;

    private  String phoneNumber;

    private String email;

    private String city;

    //fix it later
    private Long ownerId;

    private LocalTime openingTime;

    private LocalTime closingTime;

}
