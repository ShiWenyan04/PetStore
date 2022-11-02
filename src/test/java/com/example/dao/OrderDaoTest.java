package com.example.dao;

import com.example.domain.CartItem;
import com.example.domain.Order;
import com.example.domain.ShoppingCart;
import com.example.domain.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderDaoTest {
    private ShoppingCart cart;
    private UserDao userDao;
    private User user;
    private OrderDao orderDao;

    private void print(){
        System.out.println("-----账户余额:"+user.getDeposit()+" 购物车总金额："+cart.getTotalMoney()+"------");
    }
    private void printOrder(){
        List<Order> orderList = orderDao.getListByUserId(user.getId());
        for (Order order : orderList) {
            System.out.println("订单："+order.getId()+ " 总金额："+order.getTotalprice()+" 创建日期："+order.getCreatedate());
        }
    }
    //每个测试方法执行前，初始化购物车对象和用户对象
    @BeforeEach
    public void init(){
        orderDao = new OrderDao();
        userDao = new UserDao();
        user = userDao.getByEmailAndPwd("tommy@qq.com","1234@qwer");
        cart = new ShoppingCart();
        cart.add(15,1);//购物车添加 编号id为15的宠物，数量quantity为2,单价为1700
        cart.add(10,1);//购物车添加 编号id为10的宠物，数量quantity为3,单价为90
    }

    @Test
    void checkDeposit() {
        //账户余额充足 checkDeposit方法返回true
        user.setDeposit(1790);
        print();
        Boolean result = orderDao.checkDeposit(user,cart);
        assertEquals(true,result);

        //账户余额不足 checkDeposit方法返回false
        user.setDeposit(1789);
        print();
        result = orderDao.checkDeposit(user,cart);
        assertEquals(false,result);
    }

    @Test
    void checkStock() {
        //宠物库存充足 checkStock方法返回true
        Boolean result = orderDao.checkStock(cart);
        assertEquals(true,result);

        //宠物库存不足 checkStock方法返回false
        cart.add(10,10);//购物车添加 编号id为10的宠物，数量quantity为10
        result = orderDao.checkStock(cart);
        assertEquals(false,result);
    }

    @Test
    void add() {
        userDao.recharge(user.getId(),1790);
        user = userDao.getByEmailAndPwd("tommy@qq.com","1234@qwer");
        print();
        String msg = orderDao.add(user,cart);
        assertEquals("订单创建成功",msg);
        printOrder();
    }

    @Test
    void getListByUserId() {
        List<Order> orderList = orderDao.getListByUserId(user.getId());
        assertEquals(false,orderList.isEmpty());//断言 列表orderList不为空
        printOrder();
    }
}