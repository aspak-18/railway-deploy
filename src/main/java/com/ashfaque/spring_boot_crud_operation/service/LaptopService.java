package com.ashfaque.spring_boot_crud_operation.service;

import com.ashfaque.spring_boot_crud_operation.dao.LaptopDao;
import com.ashfaque.spring_boot_crud_operation.entity.Laptop;
import com.ashfaque.spring_boot_crud_operation.response.ResponseStructure;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class LaptopService {

    @Autowired
    private LaptopDao dao;
    @Autowired
    private ResponseStructure<Laptop> responseStructure;

    public ResponseStructure<Laptop> saveLaptopService(Laptop laptop){
        Laptop laptop1=dao.saveLaptop(laptop);
        if (laptop1!=null){
            responseStructure.setStatusCode(HttpStatus.CREATED.value());
            responseStructure.setDescription("Save methoed in using service layer");
            responseStructure.setMessage("Data Stored");
            responseStructure.setData(laptop1);
            return responseStructure;
        }
        else {
            responseStructure.setStatusCode(HttpStatus.NOT_ACCEPTABLE.value());
            responseStructure.setDescription("Save methoed in using service layer");
            responseStructure.setMessage("Data Not Stored");
            responseStructure.setData(laptop1);
            return responseStructure;
        }
    }
}
