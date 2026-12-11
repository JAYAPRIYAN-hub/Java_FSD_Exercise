package com.example.usermanagement.service;

import com.example.usermanagement.dto.UserRequest;
import com.example.usermanagement.model.User;
import com.example.usermanagement.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User create(UserRequest request) {
        if (repository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("A user with this email already exists");
        }
        return repository.save(new User(request.name(), request.email(), request.phone()));
    }

    public List<User> findAll() {
        return repository.findAll();
    }

    public User findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    public User update(Long id, UserRequest request) {
        User user = findById(id);
        if (!user.getEmail().equalsIgnoreCase(request.email())
                && repository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("A user with this email already exists");
        }
        user.setName(request.name());
        user.setEmail(request.email());
        user.setPhone(request.phone());
        return repository.save(user);
    }

    public void delete(Long id) {
        User user = findById(id);
        repository.delete(user);
    }
}
