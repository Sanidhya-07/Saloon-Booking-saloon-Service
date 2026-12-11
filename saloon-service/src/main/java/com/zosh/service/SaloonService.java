package com.zosh.service;

import com.zosh.DTO.SaloonRequestDTO;
import com.zosh.DTO.SaloonResponseDTO;
import com.zosh.DTO.UserDTO;
import com.zosh.mapper.SaloonMapper;
import com.zosh.model.Saloon;
import com.zosh.repository.SaloonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SaloonService {

    private final SaloonRepository saloonRepository;
    private final SaloonMapper saloonMapper;


    @Autowired
    public SaloonService(SaloonRepository saloonRepository) {
        this.saloonRepository = saloonRepository;
        this.saloonMapper = new SaloonMapper();

    }


    //...1
    public SaloonResponseDTO createSaloon(SaloonRequestDTO saloonrequestdto) {

        UserDTO userdto=new UserDTO();
        userdto.setId(1L);

        Saloon saloonToSave=saloonMapper.SaloonRequestDtoToSaloon(saloonrequestdto);
        saloonRepository.save(saloonToSave);

        //convert actual saloon object to saloon response DTO
        return saloonMapper.SaloonToSaloonResponseDTO(saloonToSave);
    }

    //...2
    public SaloonResponseDTO updatedSaloon(SaloonRequestDTO saloonRequestDTO, long saloonId) throws Exception {

        UserDTO userdto=new UserDTO();
        userdto.setId(1L);

        Saloon ExistingSaloon = saloonRepository.findById(saloonId).orElseThrow(()->new RuntimeException("Saloon not Exists."));

        if( (userdto.getId()).equals(saloonRequestDTO.getOwnerId()) ){
              Saloon updatedSaloon =saloonMapper.SaloonRequestDtoToSaloon(saloonRequestDTO);
              saloonRepository.save(updatedSaloon);

              return saloonMapper.SaloonToSaloonResponseDTO(updatedSaloon);
        }
        throw new Exception("NO Access") ;

    }

    //...3
    public SaloonResponseDTO getSaloonById(Long saloonId) {

        Saloon existingSaloon = saloonRepository.findById(saloonId).orElseThrow(()->new RuntimeException("Saloon not Exists."));
        return saloonMapper.SaloonToSaloonResponseDTO(existingSaloon);
    }

    //...4
    public List<SaloonResponseDTO> getAllSaloons() {
        List<Saloon> saloonlist = saloonRepository.findAll();
        return saloonlist.stream()
                .map((saloon) -> saloonMapper.SaloonToSaloonResponseDTO(saloon))
                .toList();
    }

    //...5
    public SaloonResponseDTO getSaloonByOwnerId(Long ownerId) {
         Saloon saloon = saloonRepository.findByOwnerId(ownerId).orElseThrow(()->new RuntimeException("Saloon with this ownerId not Exists."));
         return  saloonMapper.SaloonToSaloonResponseDTO(saloon);

    }

    //...6
    public List<SaloonResponseDTO> searchSaloonByCity(String city) {
        List<Saloon> saloonList = saloonRepository.searchByCity(city);

        return saloonList.stream()
                .map(saloonMapper::SaloonToSaloonResponseDTO)
                .toList();
    }
}
