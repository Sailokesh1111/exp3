package com.klu.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "product_sequence")
public class ProductSequence {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int id;

    private String name;
    private double price;

    public ProductSequence() {}

    public ProductSequence(String name, double price) {
        this.name = name;
        this.price = price;
    }
}