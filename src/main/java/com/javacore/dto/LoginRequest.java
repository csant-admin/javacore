package com.javacore.dto;

public class LoginRequest {
    private String userName;
    private String password;
    /**
     * Add Getters and Setters for UserName
     * @return String return the userName
     */
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    /**
     * Add Getters and Setters for Password
     * @return String return the password
     */
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
