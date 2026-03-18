package entity;

import java.util.Scanner;

public class PhysicalProduct extends Product{
    private double weight;
    public PhysicalProduct(String id, String name, double price, double weight) {
        super(id, name, price);
        this.weight = weight;
    }

    @Override
    public void displayInfo() {
        System.out.printf("Physical id: %s  name: %s  price: %.2f  weight: %.2f kg %n", id, name, price, weight);
    }
}
