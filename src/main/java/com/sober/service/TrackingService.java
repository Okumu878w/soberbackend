package com.sober.service;

import com.sober.model.Goal;
import com.sober.model.TrackingLog;
import com.sober.model.User;
import com.sober.repository.GoalRepository;
import com.sober.repository.TrackingLogRepository;
import com.sober.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TrackingService {

    private final TrackingLogRepository trackingLogRepository;
    private final GoalRepository goalRepository;
    private final UserRepository userRepository;

    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Transactional
    public TrackingLog logToday(int drinksConsumed,
                                String mood, String notes) {
        User user = getCurrentUser();
        LocalDate today = LocalDate.now();
        Optional<TrackingLog> existing =
                trackingLogRepository.findByUserIdAndLogDate(user.getId(), today);

        TrackingLog log = existing.orElse(
                TrackingLog.builder().user(user).logDate(today).build());
        log.setDrinksConsumed(drinksConsumed);
        log.setAlcoholFreeDay(drinksConsumed == 0);
        log.setMood(mood);
        log.setNotes(notes);
        return trackingLogRepository.save(log);
    }

    @Transactional
    public TrackingLog logSobrietyCheck(int score, long reactionTimeMs,
                                        int accuracy, boolean isBaseline) {
        User user = getCurrentUser();
        LocalDate today = LocalDate.now();
        Optional<TrackingLog> existing =
                trackingLogRepository.findByUserIdAndLogDate(user.getId(), today);

        TrackingLog log = existing.orElse(
                TrackingLog.builder().user(user).logDate(today).build());
        log.setSobrietyScore(score);
        log.setReactionTimeMs(reactionTimeMs);
        log.setAccuracy(accuracy);
        log.setSobrietyCheckCompleted(true);
        log.setBaselineCheck(isBaseline);
        return trackingLogRepository.save(log);
    }

    public List<TrackingLog> getMyLogs() {
        return trackingLogRepository
                .findByUserIdOrderByLogDateDesc(getCurrentUser().getId());
    }

    public List<TrackingLog> getLogsInRange(LocalDate start, LocalDate end) {
        return trackingLogRepository
                .findByUserIdAndDateRange(getCurrentUser().getId(), start, end);
    }

    public long getTotalAlcoholFreeDays() {
        return trackingLogRepository
                .countAlcoholFreeDays(getCurrentUser().getId());
    }

    @Transactional
    public Goal createGoal(Goal goal) {
        goal.setUser(getCurrentUser());
        return goalRepository.save(goal);
    }

    public List<Goal> getMyGoals() {
        return goalRepository
                .findByUserIdAndIsActiveTrueOrderByCreatedAtDesc(
                        getCurrentUser().getId());
    }

    @Transactional
    public Goal markGoalComplete(String goalId) {
        Goal goal = goalRepository.findById(goalId)
                .orElseThrow(() -> new RuntimeException("Goal not found"));
        goal.setCompleted(true);
        return goalRepository.save(goal);
    }
}