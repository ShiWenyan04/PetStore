package com.example.dao;

import com.example.domain.CartItem;
import com.example.domain.ShoppingCart;
import com.example.domain.User;
import com.example.utils.JDBCUtils;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class OrderDao {
    private JdbcTemplate template=new JdbcTemplate(JDBCUtils.getDataSource());

    //检查是否可以创建订单：（1）账户余额是否大于订单金额？（2）宠物库存是否充足？
    private Boolean check(User user, ShoppingCart cart){
        return true;
    }


    public void add(User user, ShoppingCart cart){
        //检查库存  检查客户余额是否足够
        int newOrderId = 0;
        try {
            //1.新增Order记录SQL语句，订单创建时间用MySQL内置函数 NOW()，订单状态state为'已付款'
            String sqlOrder = " INSERT INTO orders (createdate,state,user_id,name,phone,address,totalprice) " +
                              " VALUES(NOW(),'已付款',?,?,?,?,?)";
            //执行 新增Order记录 SQL语句，返回新增Order记录的自增型id，因为OrderDetail表新增记录是需要使用order_id
            KeyHolder keyHolder = new GeneratedKeyHolder();
            template.update(new PreparedStatementCreator() {
                @Override
                public PreparedStatement createPreparedStatement(Connection connection) throws SQLException {
                    PreparedStatement ps = connection.prepareStatement(sqlOrder, Statement.RETURN_GENERATED_KEYS);
                    ps.setInt(1, user.getId());
                    ps.setString(2,user.getRealname());
                    ps.setString(3,user.getPhone());
                    ps.setString(4,user.getAddress());
                    ps.setDouble(5, cart.getTotalMoney());
                    return ps;
                }
            },keyHolder);
            newOrderId= keyHolder.getKey().intValue();//获取 新增Order记录主键id的值
            //2.新增 OrderDetail 记录SQL语句，
            for (CartItem item : cart.getCartItemList()) {
                String sqlOrderDetail="INSERT INTO orderdetail(order_id,pet_id,quantity,price,subtotal) VALUES(?,?,?,?,?)";
                template.update(sqlOrderDetail, newOrderId,item.getId(),item.getPrice(),
                        item.getQuantity(),item.getPrice()*item.getQuantity());
            }
            //3.账户余额扣款SQL语句
            String sqlUser = "update users set deposit=deposit-? where id=?";
            template.update(sqlUser, cart.getTotalMoney(),user.getId());
            //4.宠物减库存SQL语句
            for (CartItem item : cart.getCartItemList()) {
                String sqlPet="update pets set stock=stock-? where id=?";
                template.update(sqlPet, item.getQuantity(),item.getId());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
