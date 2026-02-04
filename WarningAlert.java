/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai06;

/**
 *
 * @author Admin
 */
// WarningAlert.java
public class WarningAlert extends SystemAlert {
    public WarningAlert(String message) {
        super(message);
    }

    public String show() {
        return "[CANH BAO] " + message + " ! Vui long kiem tra lai.";
    }
}
