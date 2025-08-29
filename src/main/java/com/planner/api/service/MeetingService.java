package com.planner.api.service;

import com.planner.api.dto.MeetingRequestDTO;
import com.planner.api.model.Meeting;
import com.planner.api.model.User;
import com.planner.api.repository.MeetingRepository;
import com.planner.api.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class MeetingService {

    @Autowired
    private MeetingRepository meetingRepository;

    @Autowired
    private UserRepository userRepository;

    public List<Meeting> getAllMeetings() {
        return meetingRepository.findAll();
    }

    @Transactional
    public Meeting createMeeting(MeetingRequestDTO meetingDTO) {
        Meeting meeting = new Meeting();
        meeting.setTitle(meetingDTO.getTitle());
        meeting.setDate(meetingDTO.getDate());
        meeting.setTime(meetingDTO.getTime());
        meeting.setMode(meetingDTO.getMode());
        meeting.setAgenda(meetingDTO.getAgenda());
        meeting.setLocation(meetingDTO.getLocation());
        meeting.setLink(meetingDTO.getLink());
        meeting.setDuration(meetingDTO.getDuration());
        meeting.setDepartment(meetingDTO.getDepartment());

        // Find users and add them as attendees
        if (meetingDTO.getAttendeeIds() != null && !meetingDTO.getAttendeeIds().isEmpty()) {
            Set<User> attendees = new HashSet<>(userRepository.findAllById(meetingDTO.getAttendeeIds()));
            meeting.setAttendees(attendees);
        }

        return meetingRepository.save(meeting);
    }

    @Transactional
    public Optional<Meeting> updateMeeting(Long id, MeetingRequestDTO meetingDTO) {
        return meetingRepository.findById(id).map(existingMeeting -> {
            existingMeeting.setTitle(meetingDTO.getTitle());
            existingMeeting.setDate(meetingDTO.getDate());
            // ... (update other fields)

            // Clear existing attendees and add the new ones
            Set<User> attendees = new HashSet<>();
            if (meetingDTO.getAttendeeIds() != null && !meetingDTO.getAttendeeIds().isEmpty()) {
                 attendees.addAll(userRepository.findAllById(meetingDTO.getAttendeeIds()));
            }
            existingMeeting.setAttendees(attendees);

            return meetingRepository.save(existingMeeting);
        });
    }

    public boolean deleteMeeting(Long id) {
        if (meetingRepository.existsById(id)) {
            meetingRepository.deleteById(id);
            return true;
        }
        return false;
    }
}