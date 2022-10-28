package com.example.dao;

import com.example.domain.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserDaoTest {
    private UserDao userDao;

    @BeforeEach
    public void init(){
        //每个测试方法执行前，初始化UserDao对象
        userDao = new UserDao();
    }

    @Test
    void add() {
       Boolean result= userDao.add("Tommy","1234@qwer","童米米",
               "tommy@qq.com","13305718899","测试地址");
       assertEquals(true,result);
    }

    @Test
    void getByEmailAndPwd() {
        User user= userDao.getByEmailAndPwd("tommy@qq.com","1234@qwer");
        assertEquals("童米米",user.getRealname());
    }
}