package com.example.dao;

import com.example.domain.Pet;
import com.example.utils.JDBCUtils;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import java.util.List;

public class PetDao {

    private JdbcTemplate template = new JdbcTemplate(JDBCUtils.getDataSource());

    // 获取最新上架12只宠物对象列表
    public List<Pet> getNewList(){
        List<Pet> petList = null;
        try {
            String sql = "select * from pets order by id";
            petList = template.query(sql, new BeanPropertyRowMapper<>(Pet.class));
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return petList;
        }
    }
    // 获取单个宠物对象
    public Pet getById(int id){
        Pet pet = null;
        try {
            String sql = "select * from pets where id = ?";
            pet = template.queryForObject(sql,new BeanPropertyRowMapper<>(Pet.class),id);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return pet;
        }
    }
}
