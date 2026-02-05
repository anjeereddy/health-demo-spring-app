package com.example.demoapi.service;

import com.example.demoapi.dto.CreateUserRequest;
import com.example.demoapi.entity.Role;
import com.example.demoapi.entity.User;
import com.example.demoapi.repository.RoleRepository;
import com.example.demoapi.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public UserService(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    // ✅ Create User
    public User createUser(CreateUserRequest req, String cognitoId) {

        // 1️⃣ Fetch role
        Role role = roleRepository.findById(req.getRoleId())
                .orElseThrow(() -> new RuntimeException("Role not found"));

        // 2️⃣ Map DTO → Entity
        User user = new User();
        user.setFirstName(req.getFirstName());
        user.setLastName(req.getLastName());
        user.setEmail(req.getEmail());
        user.setPhoneNo(req.getPhoneNo());
        user.setGender(req.getGender());
        user.setAge(req.getAge());
        user.setCountry(req.getCountry());
        user.setAddress(req.getAddress());
        user.setPincode(req.getPincode());
        user.setRole(role);

        // 3️⃣ Audit
        user.setCreatedBy(cognitoId);

        // 4️⃣ Save to DB
        return userRepository.save(user);
    }

    // ✅ Get all users
    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // ✅ Get user by ID

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + id));
    }

    // ✅ Delete user by ID
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found with ID: " + id);
        }
        userRepository.deleteById(id);
    }

    // ✅ Optional: Update user
    public User updateUser(Long id, CreateUserRequest req) {
        User user = getUserById(id); // fetch existing user

        // Map fields
        user.setFirstName(req.getFirstName());
        user.setLastName(req.getLastName());
        user.setEmail(req.getEmail());
        user.setPhoneNo(req.getPhoneNo());
        user.setGender(req.getGender());
        user.setAge(req.getAge());
        user.setCountry(req.getCountry());
        user.setAddress(req.getAddress());
        user.setPincode(req.getPincode());

        // Update role if changed
        if (req.getRoleId() != null) {
            Role role = roleRepository.findById(req.getRoleId())
                    .orElseThrow(() -> new RuntimeException("Role not found"));
            user.setRole(role);
        }

        return userRepository.save(user);
    }
}
