package com.planner.api.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class TaskRequestDTO {
    private String title;
    private String description;
    private String status;
    private LocalDate deadline;
    private String department;
    private Long assignedToId; // <--- The ID of the user to assign the task to
}