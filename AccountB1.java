/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab09;

/**
 *
 * @author ADMIN
 */
public abstract class AccountB1 {
    protected String username;

    public AccountB1(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public abstract String getRole();
}
