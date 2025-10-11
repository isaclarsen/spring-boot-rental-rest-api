package org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.repository;

import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {

}
