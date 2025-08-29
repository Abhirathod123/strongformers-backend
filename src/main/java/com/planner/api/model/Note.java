package com.planner.api.model;
import jakarta.persistence.*;
import lombok.Data;
@Data @Entity @Table(name = "notes")
public class Note {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private String title;
    @Lob private String description;
    private String department;
    @ManyToOne @JoinColumn(name = "meeting_id") private Meeting meeting;
    @OneToOne @JoinColumn(name = "linked_task_id") private Task linkedTask;
}