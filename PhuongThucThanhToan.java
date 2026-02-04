/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai08;

/**
 *
 * @author Admin
 */
public abstract class PhuongThucThanhToan {
    protected String tenPhuongThuc;

    public PhuongThucThanhToan(String tenPhuongThuc) {
        this.tenPhuongThuc = tenPhuongThuc;
    }

    public abstract double phiGiaoDich(double soTien);

    public void hienThi() {
        System.out.println("Phuong thuc: " + tenPhuongThuc);
        System.out.println("Phi giao dich: " + phiGiaoDich(0) + " (tinh theo %)");
        System.out.println("-------------------");
    }
}
