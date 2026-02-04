/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai04;

/**
 *
 * @author Admin
 */
// ExpressShipping.java
public class ExpressShipping extends ShippingService {
    public ExpressShipping(double distance, double weight) {
        super(distance, weight);
    }

    public double calculateFee() {
        // phi nhanh hon: 30000 + 12000 moi km + 4000 moi kg
        return 30000 + (distance * 12000) + (weight * 4000);
    }
}
