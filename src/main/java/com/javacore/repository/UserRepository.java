package com.javacore.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.javacore.model.User;
import java.util.List;


public interface UserRepository extends JpaRepository<User, String> {
    User findByUserName(String username);
    @Query("SELECT u FROM User u JOIN FETCH u.userDetail")
    List<User> findAllWithUserDetail();
}

