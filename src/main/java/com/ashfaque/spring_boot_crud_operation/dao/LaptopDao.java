package com.ashfaque.spring_boot_crud_operation.dao;

import com.ashfaque.spring_boot_crud_operation.entity.Laptop;
import com.ashfaque.spring_boot_crud_operation.repository.LaptopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

//
@Repository
public class LaptopDao {
    @Autowired
    LaptopRepository laptopRepository;

    public Laptop saveLaptop(Laptop laptop){
        System.out.println(laptopRepository);
        return laptopRepository.save(laptop);
    }

    public List<Laptop> saveMultipleLaptopDao(List<Laptop> laptops){
        return laptopRepository.saveAll(laptops);
    }

    public Laptop getLaptopByIdDao(Integer id){
        Optional<Laptop> optional =laptopRepository.findById(id);
//        Laptop laptop=optional.get();
        // Optional class is used to fetch the data
        return optional.isPresent()?optional.get():null;
    }

    public List<Laptop> getAllLaptopByIdDao(){
        return laptopRepository.findAll();
    }

    public boolean deleteLaptopById(Integer id){
        Laptop laptop=getLaptopByIdDao(id);
        if (laptop!=null){
            laptopRepository.delete(laptop);
            return true;
        }
        else
            return false;
    }

    public boolean updateLaptopById(Integer id,String color){
        Laptop laptop=getLaptopByIdDao(id);
        if (laptop!=null){
            laptop.setColor(color);
            laptopRepository.save(laptop);
            return true;
        }
        else
            return false;
    }

    public List<Laptop> getLaptopByColorDao(String color){
        return laptopRepository.findByColor(color);
    }

    public List<Laptop> sortLaptopByPriceFromHighToLowDao(String price){
        return laptopRepository.findAll(Sort.by(Sort.Direction.DESC,price));
    }

    public Page<Laptop> displayLaptopByPaginationDao(int pagesize,int pagenumber){
        return laptopRepository.findAll(PageRequest.of(pagenumber,pagesize));
    }
}
