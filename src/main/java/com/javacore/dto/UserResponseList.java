package com.javacore.dto;

import com.javacore.model.User;
import java.util.List;

public class UserResponseList {
    private List<User> userList;

    public UserResponseList() {}
    public UserResponseList(List<User> userList) { this.userList = userList; }

    public List<User> getUserList() { return userList; }
    public void setUserList(List<User> userList) { this.userList = userList; }

    public record UserResponseDTO(
        String userId,
        String email,
        String roleId,
        String userName,
        String firstName,
        String lastName,
        String address
    ) {}
}
