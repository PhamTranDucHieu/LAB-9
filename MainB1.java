/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab09;

/**
 *
 * @author ADMIN
 */
public class MainB1 {
    public static void main(String[] args) {

        AccountB1 a1 = new AdminAccountB1("admin01");
        AccountB1 a2 = new StudentAccountB1("sv123");
        AccountB1 a3 = new GuestAccountB1("guest");

        showInfo(a1);
        showInfo(a2);
        showInfo(a3);
    }

    static void showInfo(AccountB1 acc) {
        System.out.println(
            "Username: " + acc.getUsername() +
            " | Role: " + acc.getRole()
        );
    }
}

