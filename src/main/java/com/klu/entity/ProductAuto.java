package com.klu.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "product_auto")
public class ProductAuto {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private String name;
    private double price;

    public ProductAuto() {}

    public ProductAuto(String name, double price) {
        this.name = name;
        this.price = price;
    }
}