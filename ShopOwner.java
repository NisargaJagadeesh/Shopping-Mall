package com.tnsif.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class ShopOwner {

    @Id
    private int shopOwnerId;

    private String shopOwnerName;
    private String email;
    private String phone;
    private String shopName;

    public ShopOwner() {
    }

    public ShopOwner(int shopOwnerId, String shopOwnerName, String email,
                     String phone, String shopName) {
        this.shopOwnerId = shopOwnerId;
        this.shopOwnerName = shopOwnerName;
        this.email = email;
        this.phone = phone;
        this.shopName = shopName;
    }

    public int getShopOwnerId() {
        return shopOwnerId;
    }

    public void setShopOwnerId(int shopOwnerId) {
        this.shopOwnerId = shopOwnerId;
    }

    public String getShopOwnerName() {
        return shopOwnerName;
    }

    public void setShopOwnerName(String shopOwnerName) {
        this.shopOwnerName = shopOwnerName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getShopName() {
        return shopName;
    }

    public void setShopName(String shopName) {
        this.shopName = shopName;
    }
}