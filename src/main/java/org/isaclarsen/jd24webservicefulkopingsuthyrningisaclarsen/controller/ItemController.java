package org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.controller;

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

//Fungerar korrekt, håller på med loggning (får inte loggningen till fil)
@RestController
@Validated
@RequestMapping("/api/item")
public class ItemController {

    private static final Logger logger = LoggerFactory.getLogger(ItemController.class);

    @Autowired
    private ItemService itemService;

    @GetMapping
    public ResponseEntity<List<Item>> searchItems(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category
    ){
        return ResponseEntity.ok(itemService.search(name, category));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Item> findById(@Min(1) @PathVariable Integer id){
        return ResponseEntity.ok(itemService.findItemById(id));
    }

    @PostMapping
    public ResponseEntity<Item> addItem(@Valid @RequestBody Item item){
        logger.info("POST to /api/item: " + item.getName());
        Item savedItem = itemService.addItem(item);
        logger.info(item.getName() + " Created with id: " +  savedItem.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(savedItem);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Item> updateItem(@PathVariable @Min(1) Integer id, @Valid @RequestBody Item item){
        Item updatedItem = itemService.updateItem(item);
        return ResponseEntity.ok(updatedItem);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Item> deleteItem(@PathVariable Integer id){
        Item deletedItem = itemService.findItemById(id);
        itemService.deleteItem(deletedItem);
        return ResponseEntity.ok(deletedItem);
    }
}
