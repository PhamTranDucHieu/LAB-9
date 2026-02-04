/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai03;

/**
 *
 * @author Admin
 */
public class GoogleLogin extends LoginMethod {
    public GoogleLogin(String userId) {
        super(userId);
    }

    public String login() {
        return "Dang nhap bang tai khoan Google cho user: " + getUserId();
    }
}