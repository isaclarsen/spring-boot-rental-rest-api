package org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.repository;

import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model.Rental;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RentalRepository extends JpaRepository<Rental, Integer> {
    Rental findRentalById(Integer id);
}
