package org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.service;

import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.exception.ResourceNotFoundException;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model.Item;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model.User;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    @Autowired
    private UserRepository userRepository;

    public User findUserById(int id) {
        return userRepository.findById(id)
                .orElseThrow(() -> {
                    String message = "User with id " + id + " not found";
                    logger.warn(message);
                    throw new ResourceNotFoundException(message);
                });
    }

    public List<User> searchUser(String firstName, String lastName) {
        boolean hasFirstName = firstName != null && !firstName.isBlank();
        boolean hasLastName = lastName != null && !lastName.isBlank();

        if (hasFirstName && hasLastName) {
            return userRepository.findByFirstNameAndLastName(firstName, lastName);
        } else if (hasFirstName) {
            return userRepository.findByFirstName(firstName);
        } else if (hasLastName) {
            return userRepository.findByLastName(lastName);
        } else {
            return userRepository.findAll();
        }
    }

    public User addUser(User user) {
        User savedUser = userRepository.save(user);
        logger.info("User successfully saved with id: {}", savedUser.getId());
        return savedUser;
    }

    public User updateUser(User user) {
        //Om user inte hittad av ID finns inte user
        findUserById(user.getId());
        logger.info("User successfully updated with id: {}", user.getId());
        return userRepository.save(user);
    }

    public void deleteUser(Integer id) {
        User userToDelete = findUserById(id);
        logger.info("User successfully deleted with id: {}", userToDelete.getId());
        userRepository.delete(userToDelete);
    }
}
