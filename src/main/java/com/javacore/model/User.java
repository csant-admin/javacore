package com.javacore.model;
import jakarta.persistence.*;

@Entity
@Table(name = "user")
public class User {

    @Id
    @Column(name = "userId", nullable = false)
    private String userId;
    private String userName;
    private String password;
    private String email;
    private String roleId;
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private UserDetail userDetail;


    public User() {}
    public User(String userId, String email, String roleId, String userName, String password) {
        this.userId = userId;
        this.email = email;
        this.roleId = roleId;
        this.userName = userName;
        this.password = password;
    }
    /**
     * Add Getters and Setters for UserId
     * @return String return the userId
     */
    public String getUserId() { return userId; }
     /**
     * @param userId the userId to set
     */
    public void setUserId(String userId) {this.userId = userId;}
     /**
      * Add Getters and Setters for Email
     * @return String return the email
     */
    public String getEmail() { return email; }
     /**
     * @param email the email to set
     */
    public void setEmail(String email) { this.email = email; }
    /**
     * Add Getters and Setters for RoleId
     * @return String return the roleId
     */
    public String getRoleId() { return roleId; }
     /**
     * @param roleId the roleId to set
     */
    public void setRoleId(String roleId) { this.roleId = roleId; }
    /**
     * Add Getters and Setters for UserName
     * @return String return the userName
     */
    public String getUserName() { return userName; }
    /**
     * @param userName the userName to set
     */
    public void setUserName(String userName) { this.userName = userName; }
    /**
     * @return String return the password
     */
    public String getPassword() { return password; }
    
    /**
     * @param password the password to set
     */
    public void setPassword(String password) { this.password = password; }
    public UserDetail getUserDetail() { return userDetail; }
    public void setUserDetail(UserDetail userDetail) { this.userDetail = userDetail; }
}
