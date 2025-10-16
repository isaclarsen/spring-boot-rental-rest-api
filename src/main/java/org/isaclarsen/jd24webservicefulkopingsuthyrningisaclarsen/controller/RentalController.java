package org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model.dto.rental.CreateRentalRequestDTO;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model.dto.rental.RentalResponseDTO;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model.dto.rental.UpdateRentalRequestDTO;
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

    @Operation(
            summary = "Get all rentals",
            description = "Returns a list of all rentals."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Successful operation",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = RentalResponseDTO.class)))
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized. Invalid API Key",
                    content = @Content
            )
    })

    @GetMapping
    public List<RentalResponseDTO> findAll() {
        logger.debug("GET request to /api/rental called");
        return rentalService.findAllRentals();
    }

    @Operation(
            summary = "Get a specific rental by ID",
            description = "Returns a object of a rental"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Successful operation",
                    content = @Content(schema = @Schema(implementation = RentalResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized. Invalid API Key",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "No rental found",
                    content = @Content
            )
    })

    @GetMapping("/{id}")
    public ResponseEntity<RentalResponseDTO> findRentalById(@Min(1) @PathVariable Integer id) {
        logger.info("GET request to /api/rental called with id: " + id);
        RentalResponseDTO responseDto = rentalService.findRentalById(id);
        return ResponseEntity.ok(responseDto);
    }

    @Operation(
            summary = "Create a new rental",
            description = "Creates a new rental and post to backend. Id is generated automatically."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Rental created successfully",
                    content = @Content(schema = @Schema(implementation = RentalResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "One ore more fields are invalid in request body, read the response body for more information",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized. Invalid API Key",
                    content = @Content
            )
    })

    @PostMapping
    public ResponseEntity<RentalResponseDTO> addRental(@Valid @RequestBody CreateRentalRequestDTO rentalDto) {
        logger.info("POST request recieved to create a rental for User ID: {} and Item ID: {}", rentalDto.getUserId(), rentalDto.getItemId());
        RentalResponseDTO savedRental = rentalService.addRental(rentalDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedRental);
    }

    @Operation(
            summary = "Update rental",
            description = "Update rental in backend"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Successful operation",
                    content = @Content(schema = @Schema(implementation = RentalResponseDTO.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "One ore more fields are invalid in request body, read the response body for more information",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized. Invalid API Key",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "No rental found",
                    content = @Content
            )
    })

    @PutMapping("/{id}")
    public ResponseEntity<RentalResponseDTO> updateRental(@Valid @RequestBody UpdateRentalRequestDTO rentalDto, @PathVariable Integer id) {
        logger.info("PUT request recieved to /api/rental called with id: " + id);
        RentalResponseDTO updatedRental = rentalService.updateRental(id, rentalDto);
        return ResponseEntity.ok(updatedRental);
    }

    @Operation(
            summary = "Delete rental",
            description = "Delete rental in backend, does not return any content"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "User deleted successfully"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized. Invalid API Key",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "No user found",
                    content = @Content
            )
    })

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRental(@PathVariable Integer id) {
        logger.info("DELETE request recieved to /api/rental called with id: " + id);
        rentalService.deleteRental(id);
        return ResponseEntity.noContent().build();
    }
}
