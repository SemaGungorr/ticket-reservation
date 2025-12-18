package org.example.havayolu.controller;

import java.util.List;

import org.example.havayolu.dto.CreateUcusDto;
import org.example.havayolu.dto.UcusDetailResponseDto;
import org.example.havayolu.dto.UcusDto;
import org.example.havayolu.entity.Ucus;
import org.example.havayolu.entity.enums.Sehir;
import org.example.havayolu.service.UcusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class UcusController {
	private final UcusService ucusService;

    @Autowired
    public UcusController(UcusService ucusService) {
        this.ucusService = ucusService;
    }

    @GetMapping("/available")
    public List<UcusDto> listAvailableFlights(@RequestParam Sehir departureCity, @RequestParam Sehir arrivalCity, @RequestParam String departureDate) {
        return ucusService.listAvailableFlights(departureCity, arrivalCity, departureDate);
    }
 
    @PostMapping
    public ResponseEntity<Ucus> createUcus(@RequestBody CreateUcusDto createUcus){
    	return new ResponseEntity<>(ucusService.create(createUcus),HttpStatus.CREATED);
    }
    
    @GetMapping("/details")
    public ResponseEntity<UcusDetailResponseDto> getDetail(@RequestParam int userId,@RequestParam int ucusId){
    	return new ResponseEntity<UcusDetailResponseDto>(ucusService.getDetail(userId,ucusId),HttpStatus.OK);
    }
    
}
