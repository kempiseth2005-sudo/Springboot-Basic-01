package com.kh.springboot.controller.controller;

import com.kh.springboot.controller.model.User;
import com.kh.springboot.controller.service.userService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/users")
public class userController {
    private final userService userService;

    public userController(userService userService) {
        this.userService = userService;
    }

    @GetMapping(params = "!name")
    public List<User> all() {
        return userService.all();
    }

    @GetMapping(params = "name")
    public List<User> search(@RequestParam String name) {
        return userService.search(name);
    }

    @GetMapping("/{id}")
    public User find(@PathVariable Long id) {
        return userService.find(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}

