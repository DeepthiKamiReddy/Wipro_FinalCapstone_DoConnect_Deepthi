package com.doconnect.userservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/user")     // UPDATED: All user APIs now start with /api/user
public class UserController {

    @Autowired
    private UserRepository userRepository;

    /*  
     * OPTIONAL: If you want to enable registration later through API,
     * just uncomment this method.
     *
     * @PostMapping("/register")
     * public String registerUser(@RequestBody User user) {
     *     if (userRepository.findByEmail(user.getEmail()) != null) {
     *         return "Email already registered!";
     *     }
     *     userRepository.save(user);
     *     return "User registered successfully!";
     * }
     */

    // ✅ Login User -> URL: POST /api/user/login
    @PostMapping("/login")
    public String loginUser(@RequestBody User user) {
        User existing = userRepository.findByEmail(user.getEmail());
        if (existing != null && existing.getPassword().equals(user.getPassword())) {
            return "Login successful!";
        } else {
            return "Invalid credentials!";
        }
    }

    // ✅ Get all users -> URL: GET /api/user
    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // ✅ Delete user by ID -> URL: DELETE /api/user/{id}
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return "User deleted successfully!";
        } else {
            return "User not found!";
        }
    }
}
