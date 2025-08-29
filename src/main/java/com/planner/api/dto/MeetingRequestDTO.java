package com.planner.api.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Set;

@Data
public class MeetingRequestDTO {
    private String title;
    private LocalDate date;
    private LocalTime time;
    private Integer duration;
    private String mode;
    private String location;
    private String link;
    private String department;
    private String agenda;

    // This will be a list of user IDs to be added as attendees
    private Set<Long> attendeeIds;
}