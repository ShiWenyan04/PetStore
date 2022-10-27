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
            String sql = "insert into users(username, pwd, realname,email,phone,address,deposit) values(?,?,?,?,?,?,0)";
            //2.密码文本使用MD5加密
            String pwdMD5= DigestUtils.md5DigestAsHex(pwd.getBytes(StandardCharsets.UTF_8));
            //2.调用update方法
            affectRows = template.update(sql,username, pwdMD5, realname,email,phone,address);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return affectRows > 0;
        }
    }
}
