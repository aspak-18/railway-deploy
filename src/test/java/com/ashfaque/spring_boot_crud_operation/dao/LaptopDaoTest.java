package com.ashfaque.spring_boot_crud_operation.dao;

import com.ashfaque.spring_boot_crud_operation.entity.Laptop;
import com.ashfaque.spring_boot_crud_operation.repository.LaptopRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LaptopDaoTest {

    @Mock
    LaptopRepository laptopRepository;

    @InjectMocks
    LaptopDao dao;

    Laptop laptop;

    @BeforeEach
    void createObjectLaptop(){
        laptop=new Laptop(534,"afsdf","fadfgs",16515.55);
    }

    @AfterEach
    void destroyObjectLaptop() {
        laptop=null;
        System.out.println(laptop);
    }

    @Test
    void testSaveLaptopDao(){

        when(laptopRepository.save(laptop)).thenReturn(laptop);

        Laptop laptop1=dao.saveLaptop(laptop);

        verify(laptopRepository,times(1)).save(laptop);

        assertNotNull(laptop1);

        assertEquals(534,laptop1.getId());
    }

    @Test
    void testGetLaptopByIdDao() {

        Laptop laptop=new Laptop(123,"HP","fadfgs",16515.55);

        when(laptopRepository.findById(123)).thenReturn(Optional.of(laptop));

        Laptop laptop1=dao.getLaptopByIdDao(123);

        verify(laptopRepository,times(1)).findById(123);

        assertNotNull(laptop1);

        assertEquals("HP",laptop1.getName());
    }

    @Test
    void testGetAllLaptop(){
        List<Laptop> laptops = Arrays.asList(
                new Laptop(123, "HP", "Model1", 16515.55),
                new Laptop(124, "Dell", "Model2", 20000.00),
                new Laptop(125, "Lenovo", "Model3", 25000.00)
        );

        when(laptopRepository.findAll()).thenReturn(laptops);

        List<Laptop> laptops1=dao.getAllLaptopByIdDao();

        verify(laptopRepository,times(1)).findAll();

        assertNotNull(laptops1);
        assertEquals("HP",laptops1.get(0).getName());
        assertEquals("Model2",laptops1.get(1).getColor());

    }
}