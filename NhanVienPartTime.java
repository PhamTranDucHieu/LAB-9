/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai07;

/**
 *
 * @author Admin
 */
// NhanVienPartTime.java
public class NhanVienPartTime extends NhanVien {
    private int soGioLam;
    private double luongGio;

    public NhanVienPartTime(String maNV, String tenNV, int soGioLam, double luongGio) {
        super(maNV, tenNV);
        this.soGioLam = soGioLam;
        this.luongGio = luongGio;
    }

    public double tinhLuong() {
        return soGioLam * luongGio;
    }
}
