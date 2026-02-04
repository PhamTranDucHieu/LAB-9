/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai04;

/**
 *
 * @author Admin
 */
public class ShippingService {
    protected double distance;
    protected double weight;

    public ShippingService(double distance, double weight) {
        this.distance = distance;
        this.weight = weight;
    }

    public double calculateFee() {
        return 0.0;
    }

    public double getDistance() {
        return distance;
    }

    public double getWeight() {
        return weight;
    }
}