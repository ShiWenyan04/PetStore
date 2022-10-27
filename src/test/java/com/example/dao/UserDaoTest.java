package com.example.dao;

import com.example.domain.CartItem;
import com.example.domain.ShoppingCart;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserDaoTest {
    private UserDao userDao;

    @BeforeEach
    public void init(){
        userDao = new UserDao();//每个测试方法执行前，初始化UserDao对象
    }

    @Test
    void add() {
       Boolean result= userDao.add("Marry","1k2k3k4k","玛利亚",
               "marry@qq.com","13305758899","测试地址测试地址测试地址测试地址测试地址");
        assertEquals(true,result);
    }
}