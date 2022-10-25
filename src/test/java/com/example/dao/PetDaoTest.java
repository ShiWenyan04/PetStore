package com.example.dao;

import com.example.domain.Pet;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PetDaoTest {

    @Test
    void getNewList() {
        PetDao petDao = new PetDao();//创建需要测试的PetDao对象
        List<Pet> newPetList = petDao.getNewList();//执行被测试方法
        assertEquals(12,newPetList.size());//断言：测试结果列表大小是否为12

        for (Pet pet : newPetList) {  //输出宠物信息，非必须代码，
            System.out.println(pet.getTitle());
        }
    }

    @Test
    void getById() {
        PetDao petDao = new PetDao();
        Pet pet = petDao.getById(1);
        assertEquals(1,pet.getId());
        System.out.println(pet.getTitle());//输出宠物名称，非必须代码，
    }
}