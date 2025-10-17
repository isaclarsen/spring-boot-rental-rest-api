package org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.repository;


import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Integer> {
    List<User> findByFirstName(String firstName);

    List<User> findByLastName(String lastName);

    List<User> findByFirstNameAndLastName(String firstName, String lastName);

}
