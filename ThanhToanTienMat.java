/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai08;

/**
 *
 * @author Admin
 */
public class ThanhToanTienMat extends PhuongThucThanhToan implements ThanhToan {
    public ThanhToanTienMat() {
        super("Tien mat");
    }

    public double phiGiaoDich(double soTien) {
        return 0.0;
    }

    public double thanhToan(double soTien) {
        double phi = phiGiaoDich(soTien);
        return soTien + phi;
    }
}
