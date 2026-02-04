/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai06;

/**
 *
 * @author Admin
 */
// SuccessAlert.java
public class SuccessAlert extends SystemAlert {
    public SuccessAlert(String message) {
        super(message);
    }

    public String show() {
        return "[THANH CONG] " + message + " da hoan tat.";
    }
}
