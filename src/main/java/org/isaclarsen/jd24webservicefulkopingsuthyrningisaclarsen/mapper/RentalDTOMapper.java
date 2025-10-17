package org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.mapper;

import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model.Item;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model.Rental;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model.User;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model.dto.rental.CreateRentalRequestDTO;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model.dto.rental.RentalResponseDTO;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model.dto.rental.UpdateRentalRequestDTO;
import org.springframework.stereotype.Component;

import java.util.function.Function;

//Klassen är en mapper funktion för rentalDTO
@Component
public class RentalDTOMapper implements Function<Rental, RentalResponseDTO> {
    //Rental entitet -> RentalDTO
    @Override
    public RentalResponseDTO apply(Rental rental) {
        RentalResponseDTO responseDTO = new RentalResponseDTO();
        responseDTO.setId(rental.getId());
        responseDTO.setStartDate(rental.getStartDate());
        responseDTO.setEndDate(rental.getEndDate());

        RentalResponseDTO.UserSummaryDto userSummaryDto = new RentalResponseDTO.UserSummaryDto();
        userSummaryDto.setId(rental.getUser().getId());
        userSummaryDto.setFirstName(rental.getUser().getFirstName());
        userSummaryDto.setLastName(rental.getUser().getLastName());

        RentalResponseDTO.ItemSummaryDto itemSummaryDto = new RentalResponseDTO.ItemSummaryDto();
        itemSummaryDto.setId(rental.getItem().getId());
        itemSummaryDto.setName(rental.getItem().getName());

        responseDTO.setUser(userSummaryDto);
        responseDTO.setItem(itemSummaryDto);

        return responseDTO;
    }

    //RentalDTO -> Rental entitet
    public Rental toEntity(CreateRentalRequestDTO createRentalRequestDTO, User user, Item tem) {
        Rental rental = new Rental();
        rental.setStartDate(createRentalRequestDTO.getStartDate());
        rental.setEndDate(createRentalRequestDTO.getEndDate());

        rental.setUser(user);
        rental.setItem(tem);

        return rental;
    }

    //Rental Entitet -> updateRentalRequestDTO
    public void updateEntityFromDTO(Rental rental, UpdateRentalRequestDTO updateRentalRequestDTO) {
        rental.setStartDate(updateRentalRequestDTO.getStartDate());
        rental.setEndDate(updateRentalRequestDTO.getEndDate());
    }
}
