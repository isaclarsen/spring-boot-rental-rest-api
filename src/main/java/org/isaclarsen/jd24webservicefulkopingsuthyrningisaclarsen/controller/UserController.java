package org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model.Item;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model.User;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.service.UserService;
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
@RequestMapping("/api/user")
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private UserService userService;

    @Operation(
            summary = "Get all users",
            description = "Returns a list of all users, can be filtered with first name and last name"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Successful operation",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = User.class)))
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized. Invalid API Key",
                    content = @Content
            )
    })

    @GetMapping
    public ResponseEntity<List<User>> searchUser(
            @Parameter(description = "Filter users by first name") @RequestParam(required = false) String firstName,
            @Parameter(description = "Filter users by last name") @RequestParam(required = false) String lastName
    ) {
        logger.debug("GET to /api/user called with firstName: {} and lastName: {}", firstName, lastName);
        return ResponseEntity.ok(userService.searchUser(firstName, lastName));
    }

    @Operation(
            summary = "Get a specific user by ID",
            description = "Returns a object of user"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Successful operation",
                    content = @Content(schema = @Schema(implementation = User.class))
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

    @GetMapping("/{id}")
    public ResponseEntity<User> findUserById(@Min(1) @PathVariable Integer id) {
        logger.debug("GET to /api/user called with ID: {}", id);
        return ResponseEntity.ok(userService.findUserById(id));
    }

    @Operation(
            summary = "Create a new user",
            description = "Create a new user and post to backend. Id is generated automatically."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "User created successfully",
                    content = @Content(schema = @Schema(implementation = User.class))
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
    public ResponseEntity<User> createUser(@Valid @RequestBody User user) {
        logger.info("POST to /api/user with ID: {}", user.getId());
        User savedUser = userService.addUser(user);
        logger.info("User successfully created with ID: {}", savedUser.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }

    @Operation(
            summary = "Update user",
            description = "Update user in backend"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Successful operation",
                    content = @Content(schema = @Schema(implementation = User.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "One or more fields are invalid",
                    content = @Content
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

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable @Min(1) Integer id, @Valid @RequestBody User user) {
        user.setId(id);
        User updatedUser = userService.updateUser(user);
        logger.info("User updated with id: {}", updatedUser.getId());
        return ResponseEntity.ok(updatedUser);
    }

    @Operation(
            summary = "Delete user",
            description = "Delete user in backend, does not return any content"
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
    public ResponseEntity<Void> deleteUser(@PathVariable Integer id) {
        userService.deleteUser(id);
        logger.info("User deleted with ID: {}", id);
        return ResponseEntity.noContent().build();
    }

}
