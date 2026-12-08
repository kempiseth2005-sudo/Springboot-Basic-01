package com.kh.springboot.controller.model;

public record User(
        Long id,
        String name,
        int age
) {}