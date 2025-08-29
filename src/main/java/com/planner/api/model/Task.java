package com.planner.api.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "tasks")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String status;
    private LocalDate deadline;
    private String department;

    @ManyToOne // A task is assigned to one user
    @JoinColumn(name = "assigned_to_id")
    private User assignedTo;
}