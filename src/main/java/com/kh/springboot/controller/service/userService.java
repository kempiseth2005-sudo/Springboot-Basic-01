package com.kh.springboot.controller.service;

import com.kh.springboot.controller.model.User;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.Optional;

@Service
public class userService {
    private final List<User> users = List.of(
            new User(1L, "Piseth", 21),
            new User(2L, "Visal", 21),
            new User(3L, "Hong", 20),
            new User(4L, "Long", 24)
    );

    public List<User> all() {
        return users;
    }

    public Optional<User> find(Long id) {
        return users.stream()
                .filter(user -> user.id().equals(id))
                .findFirst();
    }

    public List<User> search(String name) {
        String query = name.trim().toLowerCase(Locale.ROOT);
        return users.stream()
                .filter(user -> user.name().toLowerCase(Locale.ROOT).contains(query))
                .toList();
    }
}
