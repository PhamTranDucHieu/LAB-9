/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab09;

/**
 *
 * @author ADMIN
 */
// Lop Cha
abstract class Report {
    protected String title;

    public Report(String title) {
        this.title = title;
    }

    public abstract void generate();
}

//lop con
class PDFReport extends Report {

    public PDFReport(String title) {
        super(title);
    }

    @Override
    public void generate() {
        System.out.println("Đang tao bao cao PDF: " + title);
    }
}

class ExcelReport extends Report {

    public ExcelReport(String title) {
        super(title);
    }

    @Override
    public void generate() {
        System.out.println("Đang tao bao cao Excel: " + title);
    }
}

class WordReport extends Report {

    public WordReport(String title) {
        super(title);
    }

    @Override
    public void generate() {
        System.out.println("Đang tao bao cao Word: " + title);
    }
}

public class MainReportB2 {
    public static void main(String[] args) {

        Report r1 = new PDFReport("Bao cao doanh thu 2025");
        Report r2 = new ExcelReport("Danh sach sinh vien");
        Report r3 = new WordReport("Tong ket do an");

        generateReport(r1);
        generateReport(r2);
        generateReport(r3);
    }

    static void generateReport(Report r) {
        r.generate();
    }
}
