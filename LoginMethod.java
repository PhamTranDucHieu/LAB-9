/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai03;

/**
 *
 * @author Admin
 */
public class LoginMethod {
    private String userId;

    public LoginMethod(String userId) {
        this.userId = userId;
    }

    public String getUserId() {
        return userId;
    }

    public String login() {
        return "Dang nhap mac dinh cho user: " + userId;
    }
}
