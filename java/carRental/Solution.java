package carRental;

import java.io.*;
import java.util.*;

class Solution {
    public static void main(String[] args) {
        Vehicle[] vehicles = { new Car("Clio"), new Truck("Iveco"), new Bike("VTT") };
        int[] days = { 3, 3, 7 };
        int total = 0;

        for (int i = 0; i < vehicles.length; i++) {
            int price = vehicles[i].rentalPrice(days[i]);
            System.out.println(vehicles[i].getName() + " : " + price);
            total += price;
        }
        System.out.println("Total : " + total);
    }
}