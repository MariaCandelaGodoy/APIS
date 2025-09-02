package com.uade.tpo.demo.service;
import com.uade.tpo.demo.entity.Role;
//nuevo
import com.uade.tpo.demo.entity.User;
import com.uade.tpo.demo.entity.Role;
import com.uade.tpo.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User saveUser(User user) {
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

     public User registerUser(User user) {
        user.setRole(Role.USER);
        return userRepository.save(user);
    }

    public User registerSeller(User user) {
        user.setRole(Role.SELLER);
        return userRepository.save(user);
    }

    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    public User updateUser(Long id, User userData) {
        return null; // temporal
    }
    
}
