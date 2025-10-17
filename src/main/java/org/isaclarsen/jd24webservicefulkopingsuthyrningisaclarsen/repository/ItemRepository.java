package org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.repository;

import org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ItemRepository extends JpaRepository<Item, Integer> {
    List<Item> findByNameAndCategory(String name, String category);

    List<Item> findByName(String name);

    List<Item> findByCategory(String category);
}
