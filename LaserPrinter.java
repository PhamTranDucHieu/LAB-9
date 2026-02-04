/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai05;

/**
 *
 * @author Admin
 */
// LaserPrinter.java
public class LaserPrinter extends Printer {
    public LaserPrinter(String printerName) {
        super(printerName);
    }

    public String print() {
        return "May in laser " + getPrinterName() + " dang in nhanh va chat luong cao";
    }
}
