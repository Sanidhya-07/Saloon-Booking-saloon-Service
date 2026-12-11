package com.zosh.controller;


import com.zosh.DTO.SaloonRequestDTO;
import com.zosh.DTO.SaloonResponseDTO;
import com.zosh.mapper.SaloonMapper;
import com.zosh.service.SaloonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/saloon")
public class SaloonController {

    private final SaloonService saloonService;
    private SaloonMapper saloonMapper;

    @Autowired
    public SaloonController(SaloonService saloonService) {
        this.saloonService = saloonService;

    }


    @PostMapping("/create")
    public ResponseEntity<SaloonResponseDTO> createSaloon(@RequestBody SaloonRequestDTO saloonrequestdto) {

        SaloonResponseDTO newSaloon = saloonService.createSaloon(saloonrequestdto);

        return ResponseEntity.status(HttpStatus.CREATED).body(newSaloon);

    }

    @PatchMapping("/update/{saloonId}")
    public ResponseEntity<SaloonResponseDTO> updateSaloon(@RequestBody SaloonRequestDTO saloonRequestDTO, @PathVariable long saloonId) throws Exception {

        SaloonResponseDTO updatedSaloon = saloonService.updatedSaloon(saloonRequestDTO,saloonId);

        return  ResponseEntity.status(HttpStatus.OK).body(updatedSaloon);
    }

    @GetMapping("/{saloonId}")
    public ResponseEntity<SaloonResponseDTO> getSaloonById(@PathVariable Long saloonId) {

        SaloonResponseDTO saloon = saloonService.getSaloonById(saloonId);
        return ResponseEntity.ok(saloon);
    }

    @GetMapping()
    public ResponseEntity<List<SaloonResponseDTO>> getAllSaloons() {
        List<SaloonResponseDTO> saloonList = saloonService.getAllSaloons();
        return ResponseEntity.ok(saloonList);
    }

    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<SaloonResponseDTO> getSaloonByOwnerId(@PathVariable Long ownerId) {
        SaloonResponseDTO saloons = saloonService.getSaloonByOwnerId(ownerId);
        return ResponseEntity.status(HttpStatus.OK).body(saloons);
    }

    @GetMapping("/search")
    public ResponseEntity<List<SaloonResponseDTO>> searchSaloonByCity(@RequestParam String city) {
        List<SaloonResponseDTO> saloonList = saloonService.searchSaloonByCity(city);
        return ResponseEntity.ok(saloonList);
    }
}
