package com.example.domain;

import com.example.dao.PetDao;
import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    //购物车内购物项对象列表
    private List<CartItem> cartItemList;
    public List<CartItem> getCartItemList() {
        return cartItemList;
    }
    public void setCartItemList(List<CartItem> cartItemList) {
        this.cartItemList = cartItemList;
    }

    //购物车构造函数，初始化内部购物项列表对象
    public ShoppingCart() {
        this.cartItemList = new ArrayList<CartItem>();
    }

    //获取购物车内宠物数量
    public int getTotalCount(){
        int count = 0;
        for (CartItem item :
                this.cartItemList) {
            count += item.getQuantity();
        }
        return  count;
    }
    //获取购物车内宠物总金额
    public double getTotalMoney(){
        double money = 0;
        for (CartItem item :
                this.cartItemList) {
            money += item.getSubTotal();
        }
        return  money;
    }
    //将宠物做为购物项添加到购物车内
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
    //从购物车内移除购物项
    public void remove(int id){
        for (CartItem item: this.cartItemList) {
            if (item.getId() == id){
                this.cartItemList.remove(item);
                break;
            }
        }
    }
}
