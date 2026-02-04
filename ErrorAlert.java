/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai06;

/**
 *
 * @author Admin
 */
// ErrorAlert.java
public class ErrorAlert extends SystemAlert {
    public ErrorAlert(String message) {
        super(message);
    }

    public String show() {
        return "[LOI] " + message + " - He thong khong the tiep tuc.";
    }
}
