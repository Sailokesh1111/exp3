package com.klu.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "product_table")
public class ProductTable {

    @Id
    @GeneratedValue(strategy = GenerationType.TABLE)
    private int id;

    private String name;
    private double price;

    public ProductTable() {}

    public ProductTable(String name, double price) {
        this.name = name;
        this.price = price;
    }
}