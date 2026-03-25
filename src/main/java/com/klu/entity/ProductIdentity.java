package com.klu.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "product_identity")
public class ProductIdentity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private double price;

    public ProductIdentity() {}

    public ProductIdentity(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return id + " " + name + " " + price;
    }
}