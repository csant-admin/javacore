package com.javacore.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.javacore.service.sequences.CentralSequenceServices;
import com.javacore.model.User;
import com.javacore.model.UserDetail;
import com.javacore.repository.UserRepository;
import com.javacore.repository.UserDetailRepository;
import com.javacore.dto.LoginRequest;
import com.javacore.dto.RegisterRequest;
import com.javacore.dto.UserResponseList;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "*")
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class); 

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserDetailRepository userDetailRepository;

    @Autowired
    private CentralSequenceServices sequenceService;

    public UserController(UserRepository userRepository, UserDetailRepository userDetailRepository) {
        this.userRepository = userRepository;
        this.userDetailRepository = userDetailRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody LoginRequest loginRequest) {
        String userName = loginRequest.getUserName();
        String password = loginRequest.getPassword();
        logger.info("Login attempt for user: {}", userName);
        Map<String, Object> response = new HashMap<>();
        try {
            User user = userRepository.findByUserName(userName);
            if (user == null) {
                logger.warn("User not found: {}", userName);
                response.put("message", "User not found");
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
            }

            if (!user.getPassword().equals(password)) {
                logger.warn("Invalid password for user: {}", userName);
                response.put("message", "Invalid credentials");
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
            }

            logger.info("Login successful for user: {}", userName);
            response.put("message", "Login successful");
            response.put("userId", user.getUserId());
            response.put("roleId", user.getRoleId());
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            logger.error("Login process failed for user: {}", userName, e);
            response.put("message", "An error occurred during login");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        } finally {
            logger.info("Login process finished for user: {}", userName);
        }
    }

        @PostMapping("/register")
        public ResponseEntity<String> register(@RequestBody RegisterRequest registerRequest) {
            logger.info("Starting registration process...");
            try {
                String newUserId = sequenceService.generateNextUserId();
                User user = registerRequest.getUser();
                user.setUserId(newUserId);
           
                UserDetail detail = registerRequest.getUserDetail();
      
                detail.setUser(user);
                detail.setUserId(newUserId);
                userRepository.save(user);
                userDetailRepository.save(detail);
                return ResponseEntity.ok("Registration successful");

            } catch (Exception e) {
                logger.error("Registration failed", e);
                return ResponseEntity.badRequest().body("Register failed: " + e.getMessage());
            } finally {
                logger.info("Registration process finished");
            }
        }


    // @PostMapping("/register")
    // public ResponseEntity<String> register(@RequestBody RegisterRequest registerRequest) {
    //     logger.info("Starting registration process...");
    //     try {
    //         String newUserId = sequenceService.generateNextUserId();
    //         if (newUserId == null || newUserId.trim().isEmpty()) {
    //             throw new IllegalStateException("Generated user ID is null or empty.");
    //         }
            
    //         User user = registerRequest.getUser();
    //         if (user == null) {
    //             throw new IllegalArgumentException("User section missing in RegisterRequest payload.");
    //         }

    //         user.setUserId(newUserId);
    //         logger.info("Assigned UserId: {}", user.getUserId());

    //         if(userRepository.existsById(user.getUserId())){
    //             logger.warn("User with ID {} already exists", user.getUserId());
    //             return ResponseEntity.badRequest().body("User already exists");
    //         }

    //         UserDetail detail = registerRequest.getUserDetail();
    //         if (detail == null) {
    //             throw new IllegalArgumentException("UserDetail section missing in RegisterRequest payload.");
    //         }

    //         if(userDetailRepository.existsById(detail.getUserId())){
    //             logger.warn("UserDetail with ID {} already exists", detail.getUserId());
    //             return ResponseEntity.badRequest().body("UserDetail already exists");
    //         }

    //         detail.setUser(user);
    //         detail.setUserId(newUserId);
    //         logger.info("Assigned UserDetailId: {}", detail.getUserId());
    //         userRepository.save(user);
    //         userDetailRepository.save(detail);

    //         logger.info("UserDetail registered successfully with ID: {}", detail.getUserId());
    //         return ResponseEntity.ok("Registration successful");

    //     } catch (Exception e) {
    //         logger.error("Registration failed: {}", e.getMessage());
    //         return ResponseEntity.badRequest().body("Register failed" + e.getMessage());
    //     } finally {
    //         logger.info("Registration process finished");
    //     }
    // }
    @GetMapping("/detail/{userId}")
    public ResponseEntity<Map<String, Object>> getUserDetail(@PathVariable String userId) {
        logger.info("Fetching user detail for user ID: {}", userId);
        Map<String, Object> response = new HashMap<>();
        try {
            UserDetail userDetail = userDetailRepository.findById(userId).orElse(null);
            if (userDetail == null) {
                logger.warn("UserDetail not found for user ID: {}", userId);
                response.put("message", "UserDetail not found");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }

            logger.info("UserDetail found for user ID: {}", userId);
            response.put("userDetail", userDetail);
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            logger.error("Error fetching user detail for user ID: {}", userId, e);
            response.put("message", "An error occurred while fetching user detail");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        } finally {
            logger.info("Fetching user detail process finished for user ID: {}", userId);
        }
    }

    @GetMapping("/list")
    public ResponseEntity<Map<String, Object>> getUserList() {
        logger.info("Fetching user list...");
        Map<String, Object> response = new HashMap<>();

        try {
            List<User> userList = userRepository.findAllWithUserDetail();

            if (userList.isEmpty()) {
                logger.warn("No users found");
                response.put("message", "No users found");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }

            List<UserResponseList.UserResponseDTO> userResponseList = userList.stream()
                .map((User user) -> {
                    UserDetail detail = user.getUserDetail();
                    return new UserResponseList.UserResponseDTO(
                        user.getUserId(),
                        user.getEmail(),
                        user.getRoleId(),
                        user.getUserName(),
                        detail != null ? detail.getFirstName() : null,
                        detail != null ? detail.getLastName() : null,
                        detail != null ? detail.getContactNo() : null
                    );
                })
                .collect(Collectors.toList());

            response.put("userList", userResponseList);
            logger.info("User list fetched successfully with {} users", userList.size());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            logger.error("Error fetching user list: {}", e.getMessage(), e);
            response.put("message", "An error occurred while fetching user list");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        } finally {
            logger.info("Fetching user list process finished");
        }
    }
}
