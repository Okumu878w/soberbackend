package com.sober.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tracking_logs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TrackingLog {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(nullable = false)
    private LocalDate logDate;

    @Builder.Default
    private int drinksConsumed = 0;

    @Builder.Default
    private boolean alcoholFreeDay = true;

    private String mood;
    private String notes;

    // ── Sobriety Check fields ──
    private Integer sobrietyScore;
    private Long reactionTimeMs;
    private Integer accuracy;

    @Builder.Default
    private boolean sobrietyCheckCompleted = false;

    @Builder.Default
    private boolean baselineCheck = false;

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();
}