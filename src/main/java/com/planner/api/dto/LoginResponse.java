package com.planner.api.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
@Data @AllArgsConstructor
public class LoginResponse {
    private final String jwt;
    private final String name;
    private final String role;
}