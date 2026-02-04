/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai04;

/**
 *
 * @author Admin
 */
// SameDayShipping.java
public class SameDayShipping extends ShippingService {
    public SameDayShipping(double distance, double weight) {
        super(distance, weight);
    }

    public double calculateFee() {
        // phi giao trong ngay: 50000 + 20000 moi km + 8000 moi kg
        return 50000 + (distance * 20000) + (weight * 8000);
    }
}
