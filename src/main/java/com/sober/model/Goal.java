package com.sober.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "goals")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Goal {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(nullable = false)
    private String title;

    private String description;

    @Enumerated(EnumType.STRING)
    private GoalType goalType;

    private int targetDrinkLimit;
    private int targetSoberDays;
    private LocalDate targetDate;

    @Builder.Default
    private boolean isCompleted = false;

    @Builder.Default
    private boolean isActive = true;

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    public enum GoalType {
        REDUCE_CONSUMPTION, COMPLETE_SOBRIETY, SOBER_STREAK, CUSTOM
    }
}