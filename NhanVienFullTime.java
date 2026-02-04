/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai07;

/**
 *
 * @author Admin
 */
// NhanVienFullTime.java
public class NhanVienFullTime extends NhanVien {
    private double luongCoBan;
    private double thuong;

    public NhanVienFullTime(String maNV, String tenNV, double luongCoBan, double thuong) {
        super(maNV, tenNV);
        this.luongCoBan = luongCoBan;
        this.thuong = thuong;
    }

    public double tinhLuong() {
        return luongCoBan + thuong;
    }
}
