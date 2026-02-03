package com.practice.expensetrackerproject.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class User{
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

private String username;
private Long phoneNumber;
private String password;

private boolean active;

}
