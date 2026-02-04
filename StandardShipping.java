/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai04;

/**
 *
 * @author Admin
 */
// StandardShipping.java
public class StandardShipping extends ShippingService {
    public StandardShipping(double distance, double weight) {
        super(distance, weight);
    }

    public double calculateFee() {
        // phi co ban: 15000 + 5000 moi km + 2000 moi kg
        return 15000 + (distance * 5000) + (weight * 2000);
    }
}