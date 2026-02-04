/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Bai10;

/**
 *
 * @author Admin
 */
public class Main {
    public static void main(String[] args) {
        DongVat[] ds = new DongVat[4];

        ds[0] = new Cho("Buddy", 3);
        ds[1] = new Cho("Max", 5);
        ds[2] = new Chim("Chim sẻ", 2);
        ds[3] = new Chim("Dai bang", 4);

        System.out.println("DANH SACH DONG VAT");
        System.out.println("==================");

        for (int i = 0; i < ds.length; i++) {
            ds[i].hienThi();

            // kiem tra neu co the bay thi goi bay()
            if (ds[i] instanceof CoTheBay) {
                System.out.print("Hanh dong dac biet: ");
                ((CoTheBay) ds[i]).bay();
                System.out.println("-------------------");
            }
        }
    }
}
