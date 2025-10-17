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
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.service.ItemService;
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
@RequestMapping("/api/item")
public class ItemController {

    private static final Logger logger = LoggerFactory.getLogger(ItemController.class);

    @Autowired
    private ItemService itemService;

    @Operation(
            summary = "Get all items",
            description = "Returns a list of all items, can be filtered with name and category"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Successful operation",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = Item.class)))
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized. Invalid API Key",
                    content = @Content
            )
    })

    @GetMapping
    public ResponseEntity<List<Item>> searchItems(
            @Parameter(description = "Filter items by name") @RequestParam(required = false) String name,
            @Parameter(description = "Filter items by category") @RequestParam(required = false) String category
    ) {
        logger.debug("GET to /api/item called with name: {} and category: {}", name, category);
        return ResponseEntity.ok(itemService.searchItem(name, category));
    }

    @Operation(
            summary = "Get a specific item by ID",
            description = "Returns a object of item"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Successful operation",
                    content = @Content(schema = @Schema(implementation = Item.class))
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized. Invalid API Key",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "No item found",
                    content = @Content
            )
    })

    @GetMapping("/{id}")
    public ResponseEntity<Item> findItemById(@Min(1) @PathVariable Integer id) {
        logger.debug("GET to /api/item called with ID: {}", id);
        return ResponseEntity.ok(itemService.findItemById(id));
    }

    @Operation(
            summary = "Create a new item",
            description = "Create a new item and post to backend. Id is generated automatically. \n Condition is ENUM: NEW, GOOD, WORN."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Item created successfully",
                    content = @Content(schema = @Schema(implementation = Item.class))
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
    public ResponseEntity<Item> addItem(@Valid @RequestBody Item item) {
        logger.info("POST to /api/item: {}", item.getName());
        Item savedItem = itemService.addItem(item);
        logger.info("{} Created with id: {}", item.getName(), savedItem.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(savedItem);
    }

    @Operation(
            summary = "Update item",
            description = "Update item in backend"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Successful operation",
                    content = @Content(schema = @Schema(implementation = Item.class))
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
                    description = "No items found",
                    content = @Content
            )
    })

    @PutMapping("/{id}")
    public ResponseEntity<Item> updateItem(@PathVariable @Min(1) Integer id, @Valid @RequestBody Item item) {
        //Säkerställer så att rätt Item uppdateras
        item.setId(id);
        Item updatedItem = itemService.updateItem(item);
        logger.info("{} Updated with id: {}", item.getName(), updatedItem.getId());
        return ResponseEntity.ok(updatedItem);
    }

    @Operation(
            summary = "Delete item",
            description = "Delete item in backend, does not return any content"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204",
                    description = "Item deleted successfully"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Unauthorized. Invalid API Key",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "No item found",
                    content = @Content
            )
    })

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Integer id) {
        itemService.deleteItem(id);
        logger.info("Item deleted with id: {}", id);
        return ResponseEntity.noContent().build();
    }
}
