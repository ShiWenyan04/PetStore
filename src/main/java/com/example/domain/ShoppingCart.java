package com.example.domain;

import com.example.dao.PetDao;
import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private List<CartItem> cartItemList;

    public ShoppingCart() {
        this.cartItemList = new ArrayList<CartItem>();
    }

    public List<CartItem> getCartItemList() {
        return cartItemList;
    }

    public void setCartItemList(List<CartItem> cartItemList) {
        this.cartItemList = cartItemList;
    }

    public int getTotalItemCount(){
        return this.cartItemList.size();
    }

    public int getTotalCount(){
        int count = 0;
        for (CartItem item :
                this.cartItemList) {
            count += item.getQuantity();
        }
        return  count;
    }

    public double getTotalMoney(){
        double money = 0;
        for (CartItem item :
                this.cartItemList) {
            money += item.getSubTotal();
        }
        return  money;
    }


    public void add(int id,int quantity){
        PetDao petDao = new PetDao();
        Pet pet = petDao.getById(id);
        CartItem cartItem = new CartItem(id,pet.getTitle(),pet.getPrice(),quantity,pet.getPhoto());

        boolean foundFlag = false;
        for (CartItem item:
                this.cartItemList) {
            if (item.getId() == id){
                item.setQuantity(item.getQuantity() + quantity);
                foundFlag = true;
                break;
            }
        }
        if(foundFlag == false){
            this.cartItemList.add(cartItem);
        }
    }

    public void remove(int id){
        for (CartItem item: this.cartItemList) {
            if (item.getId() == id){
                this.cartItemList.remove(item);
                break;
            }
        }
    }
}
