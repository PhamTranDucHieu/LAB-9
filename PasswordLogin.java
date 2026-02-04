/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai03;

/**
 *
 * @author Admin
 */
public class PasswordLogin extends LoginMethod {
    public PasswordLogin(String userId) {
        super(userId);
    }

    public String login() {
        return "Dang nhap bang mat khau cho user: " + getUserId();
    }
}
