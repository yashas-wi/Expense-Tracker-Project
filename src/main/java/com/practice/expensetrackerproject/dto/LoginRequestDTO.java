package com.practice.expensetrackerproject.dto;
import lombok.Data;

@Data
public class LoginRequestDTO {
    private String username;
    private Long phoneNumber;
    private String password;
}
