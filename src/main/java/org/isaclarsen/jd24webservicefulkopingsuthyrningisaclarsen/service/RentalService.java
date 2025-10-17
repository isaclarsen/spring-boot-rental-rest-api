package org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.service;

import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.mapper.RentalDTOMapper;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model.dto.rental.CreateRentalRequestDTO;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model.dto.rental.RentalResponseDTO;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model.dto.rental.UpdateRentalRequestDTO;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.exception.ResourceNotFoundException;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model.Item;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model.Rental;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model.User;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.repository.ItemRepository;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.repository.RentalRepository;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RentalService {

    private static final Logger logger = LoggerFactory.getLogger(RentalService.class);

    private final RentalRepository rentalRepository;
    private final ItemRepository itemRepository;
    private final UserRepository userRepository;
    private final RentalDTOMapper rentalDTOMapper;

    //Contructor injection
    @Autowired
    public RentalService(RentalRepository rentalRepository, ItemRepository itemRepository, UserRepository userRepository, RentalDTOMapper rentalDTOMapper) {
        this.rentalRepository = rentalRepository;
        this.itemRepository = itemRepository;
        this.userRepository = userRepository;
        this.rentalDTOMapper = rentalDTOMapper;
    }

    public RentalResponseDTO findRentalById(Integer id) {
        return rentalRepository.findById(id)
                .map(rentalDTOMapper)
                .orElseThrow(() -> {
                    String message = "Rental with id: " + id + " not found";
                    logger.error(message);
                    throw new ResourceNotFoundException(message);
                });
    }

    public List<RentalResponseDTO> findAllRentals() {
        //Hämtar alla rental entiteter från databasen och omvandlar till responseDTOs
        return rentalRepository.findAll()
                .stream()
                .map(rentalDTOMapper)
                .collect(Collectors.toList());
    }

    public RentalResponseDTO addRental(CreateRentalRequestDTO rentalDto) {
        //Hämtar item som ska hyras
        Item item = itemRepository.findById(rentalDto.getItemId())
                .orElseThrow(() -> {
                    String message = "Item with id " + rentalDto.getItemId() + " not found";
                    logger.warn(message);
                    throw new ResourceNotFoundException(message);
                });
        //Hämtar användaren som ska hyra.
        User user = userRepository.findById(rentalDto.getUserId())
                .orElseThrow(() -> {
                    String message = "User with id " + rentalDto.getUserId() + " not found";
                    logger.warn(message);
                    throw new ResourceNotFoundException(message);
                });

        List<Rental> overlappingRentals = rentalRepository.findByItemIdAndEndDateAfterAndStartDateBefore(
                rentalDto.getItemId(),
                rentalDto.getStartDate(),
                rentalDto.getEndDate()
        );

        if (!overlappingRentals.isEmpty()) {
            String message = "Item with id: " + rentalDto.getItemId() + "is already rented out between " + rentalDto.getStartDate() + " and " + rentalDto.getEndDate();
            logger.warn(message);
            throw new ResourceNotFoundException(message);
        }

        item.setLastRentedDate(rentalDto.getStartDate());
        item.setTotalRentCount(item.getTotalRentCount() + 1);

        itemRepository.save(item);

        //Översätter från dto till rental entitet för att kunna spara i databas.
        Rental rental = new Rental();
        rental.setItem(item);
        rental.setUser(user);
        rental.setStartDate(rentalDto.getStartDate());
        rental.setEndDate(rentalDto.getEndDate());

        rentalRepository.save(rental);
        logger.info("Successfully created new rental with ID: {}", rental.getId());

        return rentalDTOMapper.apply(rental);
    }

    public RentalResponseDTO updateRental(Integer id, UpdateRentalRequestDTO rentalDto) {
        Rental rentalToUpdate = rentalRepository.findById(id)
                        .orElseThrow(() -> {
                            String message = "Rental with id " + id + " not found";
                            logger.warn(message);
                            throw new ResourceNotFoundException(message);
                        });

        rentalToUpdate.setStartDate(rentalDto.getStartDate());
        rentalToUpdate.setEndDate(rentalDto.getEndDate());

        Rental updatedRental = rentalRepository.save(rentalToUpdate);
        logger.info("Rental successfully updated with id: {}", id);
        return rentalDTOMapper.apply(updatedRental);
    }

    public void deleteRental(Integer id) {
        Rental rentalToDelete = rentalRepository.findById(id)
                        .orElseThrow(() -> {
                            String message = "Rental with id " + id + " not found";
                            logger.warn(message);
                            throw new ResourceNotFoundException(message);
                        });
        Item item = itemRepository.findById(rentalToDelete.getItem().getId())
                .orElseThrow(() -> {
                    String message = "Item with id " + rentalToDelete.getItem().getId() + " not found";
                    logger.warn(message);
                    throw new ResourceNotFoundException(message);
                });

        rentalRepository.delete(rentalToDelete);
        logger.info("Rental successfully deleted with id: {}", id);
    }

}
