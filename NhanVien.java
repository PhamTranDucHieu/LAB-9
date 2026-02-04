/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai07;

/**
 *
 * @author Admin
 */
public abstract class NhanVien {
    protected String maNV;
    protected String tenNV;

    public NhanVien(String maNV, String tenNV) {
        this.maNV = maNV;
        this.tenNV = tenNV;
    }

    public abstract double tinhLuong();

    public void hienThi() {
        System.out.println("Ma NV: " + maNV);
        System.out.println("Ten NV: " + tenNV);
        System.out.println("Luong: " + tinhLuong() + " VND");
        System.out.println("-------------------");
    }
}
