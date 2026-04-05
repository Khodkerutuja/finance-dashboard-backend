package com.finance.finance_dashboard.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finance.finance_dashboard.model.Role;
import com.finance.finance_dashboard.model.User;
import com.finance.finance_dashboard.repository.UserRepository;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserRepository userRepository;

    // @PostMapping
    // public User creatUser(@RequestBody User user){
    // return userRepository.save(user);
    // }

    @GetMapping
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user) {

        User existing = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));

        if (!existing.isActive()) {
            throw new RuntimeException("Inactive user cannot be updated");
        }

        user.setId(id);
        return userRepository.save(user);
    }

    @DeleteMapping("/{id}")
    public String deleteById(@PathVariable Long id) {

        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.isActive()) {
            return "User already inactive";
        }

        user.setActive(false); // soft delete
        userRepository.save(user);

        return "User deactivated";
    }

    @PostMapping
    public String createUser(@RequestBody User user) {

        if (user.getRole() == Role.VIEWER) {
            return "Viewers can not create user";
        }

        if (!user.isActive()) {
            return "User must be active";
        }

        userRepository.save(user);
        return "User Created";
    }

}
