package org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.controller;

import jakarta.validation.Valid;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.dto.rental.CreateRentalRequestDTO;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.dto.rental.RentalResponseDTO;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.dto.rental.UpdateRentalRequestDTO;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.service.RentalService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Validated
@RequestMapping("/api/rental")
public class RentalController {

    private static final Logger logger = LoggerFactory.getLogger(RentalController.class);

    @Autowired
    private RentalService rentalService;

    @GetMapping
    public List<RentalResponseDTO> findAll() {
        logger.debug("GET request to /api/rental called");
        return rentalService.findAllRentals();
    }

    @GetMapping("/{id}")
    public ResponseEntity<RentalResponseDTO> findRentalById(@PathVariable Integer id) {
        logger.info("GET request to /api/rental called with id: " + id);
        RentalResponseDTO responseDto = rentalService.findRentalById(id);
        return ResponseEntity.ok(responseDto);
    }

    @PostMapping
    public ResponseEntity<RentalResponseDTO> addRental(@Valid @RequestBody CreateRentalRequestDTO rentalDto) {
        logger.info("POST request recieved to create a rental for User ID: {} and Item ID: {}", rentalDto.getUserId(), rentalDto.getItemId());
        RentalResponseDTO savedRental = rentalService.addRental(rentalDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedRental);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RentalResponseDTO> updateRental(@Valid @RequestBody UpdateRentalRequestDTO rentalDto, @PathVariable Integer id) {
        logger.info("PUT request recieved to /api/rental called with id: " + id);
        RentalResponseDTO updatedRental = rentalService.updateRental(id, rentalDto);
        return ResponseEntity.ok(updatedRental);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRental(@PathVariable Integer id) {
        logger.info("DELETE request recieved to /api/rental called with id: " + id);
        rentalService.deleteRental(id);
        return ResponseEntity.noContent().build();
    }
}
