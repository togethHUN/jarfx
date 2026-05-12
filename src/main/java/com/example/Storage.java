package com.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Storage {
    public static List<Car> readContent() {
        try {
            return tryReadContent();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
        
    }
    private static List<Car> tryReadContent() throws FileNotFoundException{
        List<Car> carList = new ArrayList<>();

        File file = new File("jaribt.txt");

        try(Scanner sc = new Scanner(file, "utf-8")) {
            while(sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] parts = line.split(":");
                Car car = new Car();
                car.setPlate(parts[0]);
                car.setBrand(parts[1]);
                car.setYear(Integer.parseInt(parts[2]));
                car.setFuel(parts[3]);
                car.setPrice(Integer.parseInt(parts[4]));
                car.setClimate(Integer.parseInt(parts[5]) == 1);
                car.setValidityDate(LocalDate.parse(parts[6]));
                carList.add(car);
            }
        } 




        return carList;
        
    }
    
}
