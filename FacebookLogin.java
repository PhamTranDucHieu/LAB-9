/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai03;

/**
 *
 * @author Admin
 */
public class FacebookLogin extends LoginMethod {
    public FacebookLogin(String userId) {
        super(userId);
    }

    public String login() {
        return "Dang nhap bang tai khoan Facebook cho user: " + getUserId();
    }
}