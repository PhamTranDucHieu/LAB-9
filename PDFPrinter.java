/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai05;

/**
 *
 * @author Admin
 */
// PDFPrinter.java
public class PDFPrinter extends Printer {
    public PDFPrinter(String printerName) {
        super(printerName);
    }

    public String print() {
        return "May in PDF " + getPrinterName() + " dang xuat file PDF truc tiep";
    }
}
