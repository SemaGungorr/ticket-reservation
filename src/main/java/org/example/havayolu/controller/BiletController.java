package org.example.havayolu.controller;

import org.example.havayolu.dto.BiletDto;
import org.example.havayolu.dto.BiletResponseDto;
import org.example.havayolu.dto.CreateBiletDto;
import org.example.havayolu.dto.ReservedBiletDto;
import org.example.havayolu.entity.Bilet;
import org.example.havayolu.service.BiletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/bilet")
public class BiletController {

    private final BiletService biletService;

    @Autowired
    public BiletController(BiletService biletService) {
        this.biletService = biletService;
    }

    @PutMapping("/buy/{biletId}")
    public ResponseEntity<Void> buyTicket(@PathVariable int biletId) {
        boolean success = biletService.buyTicket(biletId);
        if (success) {
            return ResponseEntity.noContent().build(); // 204 No Content
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build(); // 404 Not Found
        }
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<BiletDto>> listUserTickets(@PathVariable int userId) {
        List<BiletDto> userTickets = biletService.listUserTickets(userId);
        return ResponseEntity.ok(userTickets);
    }

    @DeleteMapping("/cancel/{biletNo}")
    public ResponseEntity<Void> cancelReservation(@PathVariable int biletNo) {
        biletService.cancelReservation(biletNo);
        return ResponseEntity.noContent().build();
    }
    
    @PostMapping("/reserve")
    public ResponseEntity<ReservedBiletDto> reserveTicket(@RequestBody CreateBiletDto biletDto) {
        ReservedBiletDto reservedTicket = biletService.reservation(biletDto);
        return ResponseEntity.ok(reservedTicket);
    }

    @DeleteMapping("/refund/{biletNo}")
    public ResponseEntity<Void> refundTicket(@PathVariable int biletNo) {
        biletService.refundTicket(biletNo);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/empty-seats")
    public ResponseEntity<List<Integer>> findEmptySeats(@RequestParam int ucusId, @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date date) {
        List<Integer> occupiedSeats = biletService.findEmptySeats(ucusId, date);
        return ResponseEntity.ok(occupiedSeats);
    }
}
