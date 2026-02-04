/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai08;

/**
 *
 * @author Admin
 */
public class ThanhToanThe extends PhuongThucThanhToan implements ThanhToan {
    public ThanhToanThe() {
        super("The tin dung / the ghi no");
    }

    public double phiGiaoDich(double soTien) {
        return soTien * 0.02;
    }

    public double thanhToan(double soTien) {
        double phi = phiGiaoDich(soTien);
        return soTien + phi;
    }
}
