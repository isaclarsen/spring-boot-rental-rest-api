package org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.service;

import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.exception.ResourceNotFoundException;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model.Item;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.repository.ItemRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ItemService {

    private static final Logger logger = LoggerFactory.getLogger(ItemService.class);

    @Autowired
    private ItemRepository itemRepository;

    public Item findItemById(int id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> {
                    String message = "Item with id " + id + " not found";
                    logger.warn(message);
                    throw new ResourceNotFoundException(message);
                });
    }

    public List<Item> searchItem(String name, String category) {
        boolean hasName = name != null && !name.isBlank();
        boolean hasCategory = category != null && !category.isBlank();

        if (hasName && hasCategory) {
            return itemRepository.findByNameAndCategory(name, category);
        } else if (hasName) {
            return itemRepository.findByName(name);
        } else if (hasCategory) {
            return itemRepository.findByCategory(category);
        } else {
            return itemRepository.findAll();
        }
    }

    public Item addItem(Item item) {
        Item savedItem = itemRepository.save(item);
        logger.info("Item successfully saved with id: {}", savedItem.getId());
        return savedItem;
    }

    public Item updateItem(Item item) {
        findItemById(item.getId());
        logger.info("Item successfully updated with id: {}", item.getId());
        return itemRepository.save(item);
    }

    public void deleteItem(Integer id) {
        Item itemToDelete = findItemById(id);
        logger.info("Item successfully deleted with id: {}", itemToDelete.getId());
        itemRepository.delete(itemToDelete);
    }
}
