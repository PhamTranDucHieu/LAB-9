/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab09;

/**
 *
 * @author ADMIN
 */
public class StudentAccountB1 extends AccountB1 {

    public StudentAccountB1(String username) {
        super(username);
    }

    @Override
    public String getRole() {
        return "STUDENT";
    }
}
