/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai10;

/**
 *
 * @author Admin
 */
public abstract class DongVat {
    protected String ten;
    protected int tuoi;

    public DongVat(String ten, int tuoi) {
        this.ten = ten;
        this.tuoi = tuoi;
    }

    public abstract void keu();

    public void hienThi() {
        System.out.println("Ten: " + ten);
        System.out.println("Tuoi: " + tuoi + " tuoi");
        System.out.print("Tieng keu: ");
        keu();
        System.out.println("-------------------");
    }
}
