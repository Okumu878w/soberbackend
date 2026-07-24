package com.sober.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "virtual_support_groups")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VirtualSupportGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "host_id")
    private User host;

    @Column(nullable = false)
    private LocalDateTime scheduledTime;

    private String meetingLink;
    private String meetingId;
    private String meetingPassword;

    @Enumerated(EnumType.STRING)
    private RecurrenceType recurrence;

    private int maxParticipants;

    @ManyToMany
    @JoinTable(
            name = "group_members",
            joinColumns = @JoinColumn(name = "group_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    @Builder.Default
    private Set<User> members = new HashSet<>();

    @Builder.Default
    private boolean isActive = true;

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    public enum RecurrenceType {
        ONE_TIME, DAILY, WEEKLY, BIWEEKLY, MONTHLY
    }
}