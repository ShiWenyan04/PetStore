package com.example.dao;

import com.example.domain.User;
import com.example.utils.JDBCUtils;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.util.DigestUtils;
import java.nio.charset.StandardCharsets;

public class UserDao {
    private JdbcTemplate template=new JdbcTemplate(JDBCUtils.getDataSource());
    //用户注册
    public boolean add(String username, String pwd, String realname,String email,String phone,String address){
        int affectRows = 0;
        try {
            //1.编写sql, deposit默认为0
            String sql = "insert into users(username, pwd, realname,email,phone,address) values(?,?,?,?,?,?)";
            //2.密码文本使用MD5加密
            String pwdMD5= DigestUtils.md5DigestAsHex(pwd.getBytes(StandardCharsets.UTF_8));
            //3.调用update方法，写入数据库
            affectRows = template.update(sql,username, pwdMD5, realname,email,phone,address);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return affectRows > 0;
        }
    }
    //用户登录
    public User getByEmailAndPwd(String email, String pwd){
        User user = null;
        try {
            //1.编写sql
            String sql = "select * from users where email = ? and pwd = ?";
            //2.密码文本使用MD5加密
            String pwdMD5= DigestUtils.md5DigestAsHex(pwd.getBytes(StandardCharsets.UTF_8));
            //3.调用query方法
            user = template.queryForObject(sql, new BeanPropertyRowMapper<User>
                    (User.class), email,pwdMD5);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return user;
        }
    }
}
