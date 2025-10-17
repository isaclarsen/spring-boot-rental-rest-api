package org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.repository;

import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model.Rental;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface RentalRepository extends JpaRepository<Rental, Integer> {
    Rental findRentalById(Integer id);

    //Hittar alla rentals för ett visst item där existerande rentals slutdatum är efter det nya startdatumet
    //och existernde rentals startdatum är före nya slutdatumet
    List<Rental> findByItemIdAndEndDateAfterAndStartDateBefore(Integer itemId, LocalDate startDate, LocalDate endDate);
}
