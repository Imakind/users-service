package com.akzhan.springmvcApp.users.service;

import com.akzhan.springmvcApp.users.model.User;
import com.akzhan.springmvcApp.users.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public List<User> getAll() {
        return repo.findAll();
    }

    public User getById(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public User create(User user) {
        return repo.save(user);
    }

    public User update(Long id, User updated) {
        User user = getById(id);
        user.setUsername(updated.getUsername());
        user.setEmail(updated.getEmail());
        user.setPassword(updated.getPassword());
        return repo.save(user);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
