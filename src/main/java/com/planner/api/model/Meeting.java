// Filename: Meeting.java
package com.planner.api.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "meetings")
@ToString(exclude = "attendees") // अंतहीन लूप से बचने के लिए
public class Meeting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private LocalDate date;
    private LocalTime time;
    private Integer duration;
    private String mode;
    private String location;
    private String link;
    private String department;
    
    @Lob // बड़े टेक्स्ट के लिए
    private String agenda;

    @ManyToMany(fetch = FetchType.EAGER) // अटेंडीज़ को हमेशा मीटिंग के साथ लाएं
    @JoinTable(
            name = "meeting_attendees",
            joinColumns = @JoinColumn(name = "meeting_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    private Set<User> attendees = new HashSet<>();
}