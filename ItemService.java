package com.tnsif.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tnsif.Entity.Item;
import com.tnsif.Repository.ItemRepository;

@Service
public class ItemService {

    @Autowired
    private ItemRepository itemRepository;

    // Create or Update Item
    public Item saveItem(Item item) {
        return itemRepository.save(item);
    }

    // Get all Items
    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }

    // Get Item by ID
    public Item getItemById(int id) {
        return itemRepository.findById(id).orElse(null);
    }

    // Delete Item
    public void deleteItem(int id) {
        itemRepository.deleteById(id);
    }
}