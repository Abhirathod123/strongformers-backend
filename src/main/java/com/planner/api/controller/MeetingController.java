package com.planner.api.controller;

import com.planner.api.dto.MeetingRequestDTO; // <-- IMPORT DTO
import com.planner.api.model.Meeting;
import com.planner.api.service.MeetingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/meetings")
@CrossOrigin(origins = "http://localhost:3000")
public class MeetingController {

    @Autowired
    private MeetingService meetingService;

    @GetMapping
    public List<Meeting> getAllMeetings() {
        return meetingService.getAllMeetings();
    }

    // --- METHOD MODIFIED ---
    @PostMapping
    public Meeting createMeeting(@RequestBody MeetingRequestDTO meetingDTO) {
        return meetingService.createMeeting(meetingDTO);
    }

    // --- METHOD MODIFIED ---
    @PutMapping("/{id}")
    public ResponseEntity<Meeting> updateMeeting(@PathVariable Long id, @RequestBody MeetingRequestDTO meetingDTO) {
        return meetingService.updateMeeting(id, meetingDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMeeting(@PathVariable Long id) {
        if (meetingService.deleteMeeting(id)) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}