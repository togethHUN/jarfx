package com.example;

import java.time.LocalDate;

public class Car {
    private String plate;
    private String brand;
    private int year;
    private String fuel;
    private int price;
    private boolean climate;
    private LocalDate validityDate;
    public Car() {
    }
    public Car(String plate, String brand, int year, String fuel, int price, boolean climate, LocalDate validityDate) {
        this.plate = plate;
        this.brand = brand;
        this.year = year;
        this.fuel = fuel;
        this.price = price;
        this.climate = climate;
        this.validityDate = validityDate;
    }

    

    @Override
    public String toString() {
        return "Car [plate=" + plate + ", brand=" + brand + ", year=" + year + ", fuel=" + fuel + ", price=" + price
                + ", climate=" + climate + ", validityDate=" + validityDate + "]\n";
    }
    public String getPlate() {
        return plate;
    }
    public void setPlate(String plate) {
        this.plate = plate;
    }
    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }
    public int getYear() {
        return year;
    }
    public void setYear(int year) {
        this.year = year;
    }
    public String getFuel() {
        return fuel;
    }
    public void setFuel(String fuel) {
        this.fuel = fuel;
    }
    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }
    public boolean isClimate() {
        return climate;
    }
    public void setClimate(boolean climate) {
        this.climate = climate;
    }
    public LocalDate getValidityDate() {
        return validityDate;
    }
    public void setValidityDate(LocalDate validityDate) {
        this.validityDate = validityDate;
    }

    

    
}


