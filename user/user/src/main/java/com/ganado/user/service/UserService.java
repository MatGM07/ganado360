package com.ganado.user.service;

import com.ganado.user.model.User;
import com.ganado.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repo;

    public User createUser(User user) {
        if (repo.findByEmail(user.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email ya registrado");
        }
        user.setId(UUID.randomUUID());
        return repo.save(user);
    }

    public List<User> getAll() {
        return repo.findAll();
    }

    public Optional<User> getByEmail(String email) {
        return repo.findByEmail(email);
    }

    public Optional<User> getById(UUID id) {
        return repo.findById(id);
    }

    public User updateUser(UUID id, User updatedUser) {
        Optional<User> existing = repo.findById(id);
        if (existing.isEmpty()) {
            throw new NoSuchElementException("Usuario no encontrado con id: " + id);
        }

        User user = existing.get();
        user.setName(updatedUser.getName());
        user.setEmail(updatedUser.getEmail());
        user.setPassword(updatedUser.getPassword());

        return repo.save(user);
    }

    public void deleteUser(UUID id) {
        repo.delete(id);
    }
}
