/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai05;

/**
 *
 * @author Admin
 */
// InkPrinter.java
public class InkPrinter extends Printer {
    public InkPrinter(String printerName) {
        super(printerName);
    }

    public String print() {
        return "May in phun muc " + getPrinterName() + " dang in mau sac ruc ro";
    }
}
