package com.example.dao;

import com.example.domain.Pet;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PetDaoTest {

    @Test
    void getNewList() {
        PetDao petDao = new PetDao();
        List<Pet> newPetList = petDao.getNewList();
        assertEquals(12,newPetList.size());

        for (Pet pet : newPetList) {
            System.out.println(pet.getTitle());
        }
    }
}