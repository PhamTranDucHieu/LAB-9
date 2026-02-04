/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai06;

/**
 *
 * @author Admin
 */
public class SystemAlert {
    protected String message;

    public SystemAlert(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public String show() {
        return "Thong bao mac dinh: " + message;
    }
}
