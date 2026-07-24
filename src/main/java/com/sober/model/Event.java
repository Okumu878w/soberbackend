package com.sober.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "events")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private LocalDateTime eventDate;

    private String location;
    private String onlineLink;

    @Enumerated(EnumType.STRING)
    private EventType eventType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organizer_id")
    private User organizer;

    @ManyToMany
    @JoinTable(
            name = "event_rsvps",
            joinColumns = @JoinColumn(name = "event_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    @Builder.Default
    private Set<User> rsvpUsers = new HashSet<>();

    private int maxAttendees;
    private String imageUrl;
    private boolean isVirtual;

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    public enum EventType {
        WORKSHOP, SUPPORT_GROUP, SOCIAL, WEBINAR, OUTDOOR, OTHER
    }

    public int getRsvpCount() {
        return rsvpUsers.size();
    }
}