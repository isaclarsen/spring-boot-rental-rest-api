package org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.service;

import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model.Item;
import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ItemService {

    @Autowired
    private ItemRepository itemRepository;

    public Item findItemById(int id) {
        return itemRepository.findById(id).orElse(null);
    }

    public List<Item> search(String name, String category){
        boolean hasName = name != null && !name.isBlank();
        boolean hasCategory = category != null && !category.isBlank();

        if(hasName && hasCategory){
            return itemRepository.findByNameAndCategory(name, category);
        }else if(hasName){
            return itemRepository.findByName(name);
        }else if(hasCategory){
            return itemRepository.findByCategory(category);
        }else{
            return itemRepository.findAll();
        }
    }

    public Item addItem(Item item){
        return itemRepository.save(item);
    }

    //Tror denna kommer behöva fixas.
    public Item updateItem(Item item){
        item.setId(item.getId());
        return itemRepository.save(item);
    }

    public void deleteItem(Item item){
        itemRepository.delete(item);
    }
}
