package com.ashfaque.spring_boot_crud_operation.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
@ToString
@Setter //By default setter injection is called
@EqualsAndHashCode
@Getter
@Entity
public class Laptop implements Serializable {
    @Id
    private int id;
    private String name;
    private String color;
    private double price;
}
