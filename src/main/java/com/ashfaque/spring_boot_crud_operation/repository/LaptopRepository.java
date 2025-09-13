package com.ashfaque.spring_boot_crud_operation.repository;

import com.ashfaque.spring_boot_crud_operation.entity.Laptop;
import org.apache.catalina.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LaptopRepository extends JpaRepository<Laptop,Integer> {
    List<Laptop> findByColor(String color);
}
