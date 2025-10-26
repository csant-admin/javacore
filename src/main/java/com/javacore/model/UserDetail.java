package com.javacore.model;

import jakarta.persistence.*;

@Entity
@Table(name = "user_detail")
public class UserDetail {
    @Id
    private String userId; // same as user's ID

    private String firstName;
    private String lastName;
    private String contactNo;

    @OneToOne
    @JoinColumn(name = "UserId", referencedColumnName = "UserId")
    private User user;

    /**
     * Add Default Constructor for UserDetail
     */
    public UserDetail() {}

    /**
     * Add Constructor for UserDetail
     * @param user
     * @param lastName
     * @param firstName
     * @param contactNo
     */
    public UserDetail(User user, String lastName, String firstName, String contactNo) {
        this.user = user;
        this.lastName = lastName;
        this.firstName = firstName;
        this.contactNo = contactNo;
    }
    /**
     * Add Getters and Setters for LastName
     * @return String return the lastName
     */
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    /**
     * Add Getters and Setters for FirstName
     * @return String return the firstName
     */
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    /**
     * Add Getters and Setters for ContactNo
     * @return String return the contactNo
     */
    public String getContactNo() { return contactNo; }
    public void setContactNo(String contactNo) { this.contactNo = contactNo; }
    /**
     * Add Getters and Setters for User
     * @return User return the user
     */
    public User getUser() { return user; }
    public void setUser(User user) {
        this.user = user;
        this.userId = user.getUserId(); // sync primary key
    }
    /**
     * Add Getters and Setters for UserId
     * @return String return the userId
     */
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

}
