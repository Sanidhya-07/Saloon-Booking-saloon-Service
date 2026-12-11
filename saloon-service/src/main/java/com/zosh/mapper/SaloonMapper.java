package com.zosh.mapper;

import com.zosh.DTO.SaloonRequestDTO;
import com.zosh.DTO.SaloonResponseDTO;
import com.zosh.model.Saloon;

public class SaloonMapper {

    public Saloon SaloonRequestDtoToSaloon(SaloonRequestDTO saloonrequestdto) {

        Saloon saloon = new Saloon();


        saloon.setName(saloonrequestdto.getName());
        saloon.setImages(saloonrequestdto.getImages());
        saloon.setAddress(saloonrequestdto.getAddress());
        saloon.setPhoneNumber(saloonrequestdto.getPhoneNumber());
        saloon.setEmail(saloonrequestdto.getEmail());
        saloon.setCity(saloonrequestdto.getCity());

        //we will fix it later
        saloon.setOwnerId(saloonrequestdto.getOwnerId());

        saloon.setOpeningTime(saloonrequestdto.getOpeningTime());
        saloon.setClosingTime(saloonrequestdto.getClosingTime());

        return saloon;

    }


    public SaloonResponseDTO  SaloonToSaloonResponseDTO(Saloon saloon) {

        SaloonResponseDTO saloonrespdto = new SaloonResponseDTO();

        saloonrespdto.setName(saloon.getName());
        saloonrespdto.setAddress(saloon.getAddress());
        saloonrespdto.setEmail(saloon.getEmail());
        saloonrespdto.setCity(saloon.getCity());
        saloonrespdto.setPhoneNumber(saloon.getPhoneNumber());
        saloonrespdto.setOpeningTime(saloon.getOpeningTime());
        saloonrespdto.setClosingTime(saloon.getClosingTime());

        return saloonrespdto;
    }
}
