package com.finpulse.service;

import com.finpulse.dto.RegisterRequest;
import com.finpulse.dto.UpdateProfileRequest;
import com.finpulse.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    User registerUser(RegisterRequest request);
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    User findById(Long id);
    List<User> findAllUsers();
    List<User> findAllCustomers();
    List<User> findAllEmployees();
    User updateUser(Long id, UpdateProfileRequest request);
    void changePassword(Long userId, String oldPassword, String newPassword);
    void toggleUserStatus(Long userId);
    User addEmployee(RegisterRequest request);
    List<User> searchUsers(String keyword);
    long countUsers();
    long countCustomers();
    long countEmployees();
}