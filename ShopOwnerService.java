package com.tnsif.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tnsif.Entity.ShopOwner;
import com.tnsif.Repository.ShopOwnerRepository;

@Service
public class ShopOwnerService {

    @Autowired
    private ShopOwnerRepository shopOwnerRepository;

    // Create or Update Shop Owner
    public ShopOwner saveShopOwner(ShopOwner shopOwner) {
        return shopOwnerRepository.save(shopOwner);
    }

    // Get all Shop Owners
    public List<ShopOwner> getAllShopOwners() {
        return shopOwnerRepository.findAll();
    }

    // Get Shop Owner by ID
    public ShopOwner getShopOwnerById(int id) {
        return shopOwnerRepository.findById(id).orElse(null);
    }

    // Delete Shop Owner
    public void deleteShopOwner(int id) {
        shopOwnerRepository.deleteById(id);
    }
}