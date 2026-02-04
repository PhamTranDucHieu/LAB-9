/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai10;

/**
 *
 * @author Admin
 */
public class Chim extends DongVat implements CoTheBay {
    public Chim(String ten, int tuoi) {
        super(ten, tuoi);
    }

    public void keu() {
        System.out.println("Chip chip");
    }

    public void bay() {
        System.out.println("Dang bay tren troi...");
    }
}
