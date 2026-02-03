package com.practice.expensetrackerproject.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;

import java.time.LocalDateTime;
import java.time.Month;

@Entity
@Table(name = "expenses")
public class Expense {
    @Getter
    @Setter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Getter
    @Setter
    private String title;
    @Getter
    @Setter
    private double amount;
    @Getter
    @Setter
    private String category;
    @Getter
    @Setter
    private LocalDateTime createdAt;
    @Getter
    @Setter
    private LocalDateTime updatedAt;
    @Setter
    @Getter
    private String description;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    @Getter
    @Setter
    private Month month;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    @Getter @Setter
    private User user;


    // Constructors
    public Expense() {
    }

    public void setCreatedAt(LocalDateTime createdAt){
        this.createdAt = LocalDateTime.now();
    }

    public void setUpdatedAt(LocalDateTime updatedAt){
        this.updatedAt = LocalDateTime.now();
    }


    @Override
    public String toString() {
        return "Expense{" +
                "title" + title + '\'' +
                ", description='" + description + '\'' +
                ",category='" + category + '\'' +
                ", amount" + amount + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ",monthName=" + month +
                '}';
    }

}
