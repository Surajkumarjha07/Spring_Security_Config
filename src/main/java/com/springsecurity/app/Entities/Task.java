package com.springsecurity.app.Entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Entity(name = "tasks")
@Table(name = "tasks", indexes = {
        @Index(name = "idx_title", columnList = "title"),
        @Index(name = "idx_userId", columnList = "user_id")
}, uniqueConstraints = {
        @UniqueConstraint(columnNames = {"id"})
})
public class Task {
    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "description", nullable = true)
    private String description;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    @JsonBackReference
    private User creator;
}
