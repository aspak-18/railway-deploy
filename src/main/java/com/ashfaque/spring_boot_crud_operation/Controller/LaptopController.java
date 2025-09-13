package com.ashfaque.spring_boot_crud_operation.Controller;


import com.ashfaque.spring_boot_crud_operation.dao.LaptopDao;
import com.ashfaque.spring_boot_crud_operation.entity.Laptop;
import com.ashfaque.spring_boot_crud_operation.response.ResponseStructure;
import com.ashfaque.spring_boot_crud_operation.service.LaptopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@SuppressWarnings(value = "unused")
@RestController
public class LaptopController {

    @Autowired
    private LaptopDao laptopDao;

    @Autowired
    private LaptopService laptopService;

    @GetMapping(value = "/getTodaysDate")
    public String getTodaysDateAndTime(){
        return LocalDateTime.now()+" hello world ";
    }


    @GetMapping(value = "/additionOfTwoNumbers/{a}/{b}")
    public String additionOfTwoNumber(@PathVariable int a,@PathVariable int b){
        return "Addition of a and b is:"+(a+b);
    }

    @PostMapping(value = "/saveLaptopData")
    public Laptop saveLaptopController(@RequestBody Laptop laptop){
        return laptopDao.saveLaptop(laptop);
    }
    @PostMapping(value = "/saveLaptopDataService")
    public ResponseStructure<Laptop> saveLaptopServiceController(@RequestBody Laptop laptop){
        System.out.println(laptop);
        return laptopService.saveLaptopService(laptop);
    }

    @PostMapping(value = "/saveMultipleLaptop")
    public List<Laptop> saveMultipleController(@RequestBody List<Laptop> laptops){
        laptops.forEach(laptop -> System.out.println(laptop));
        return laptopDao.saveMultipleLaptopDao(laptops);
    }

    @GetMapping(value = "/getLaptopData/{a}")
    public Laptop getLaptopController(@PathVariable("a") int id){
        return laptopDao.getLaptopByIdDao(id);
    }

    @GetMapping(value = "/getAllLaptopData")
    public List<Laptop> getAllLaptopController(){
        return laptopDao.getAllLaptopByIdDao();
    }

    @GetMapping(value = "/deleteLaptopData/{a}")
    public boolean deleteLaptopController(@PathVariable("a") Integer id){
        return laptopDao.deleteLaptopById(id);
    }

    @PutMapping(value = "/updateLaptopData/{a}/{b}")
    public boolean updateLaptopController(@PathVariable("a") Integer id,@PathVariable("b") String color){
        return laptopDao.updateLaptopById(id,color);
    }

    @GetMapping(value = "/getLaptopByColor/{color}")
    public List<Laptop> getLaptopByColorController(@PathVariable String color){
        return laptopDao.getLaptopByColorDao(color);
    }

    @GetMapping(value = "/sortLaptopInDesc/{price}")
    public List<Laptop> sortLaptopByPriceFromHighToLowController(@PathVariable String price){
        return laptopDao.sortLaptopByPriceFromHighToLowDao(price);
    }

    @GetMapping(value = "/displayLaptopByPagination/{pagesize}/{pagenumber}")
    public Page<Laptop> displayLaptopByPaginationController(@PathVariable int pagesize, @PathVariable int pagenumber){
        return laptopDao.displayLaptopByPaginationDao(pagesize,pagenumber);
    }
}
