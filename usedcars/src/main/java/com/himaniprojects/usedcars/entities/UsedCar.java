package com.himaniprojects.usedcars.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="usedcars")
public class UsedCar {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int carId;

    @Column(nullable=false)
    private String brand;

    @Column(nullable=false)
    private String model;

    @Column(name="mfgyear", nullable=false)
    private int mfgYear;

    @Column(nullable=false)
    private int kilometers;

    @Column(nullable=false)
    private String fuelType;

    @Column(nullable=false)
    private String color;

    @Column(nullable=false)
    private float price;

    @Column(nullable=false)
    private String ownerName;

    @Column(nullable=false, length=10)
    private String mobile;

    @Column(nullable=false)
    private String status = "AVAILABLE";

    public UsedCar() {}   
}