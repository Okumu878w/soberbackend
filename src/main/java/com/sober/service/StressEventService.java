package com.sober.service;

import com.sober.dto.request.StressEventRequest;
import com.sober.dto.response.StressEventResponse;
import com.sober.dto.response.StressSummaryResponse;
import com.sober.model.StressEvent;
import com.sober.repository.StressEventRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class StressEventService {

    private final StressEventRepository repository;

    public StressEventService(StressEventRepository repository) {
        this.repository = repository;
    }

    // userId now comes from the controller's authenticated principal,
    // never from the request body — see StressEventController.
    public StressEventResponse saveOrUpdate(String userId, StressEventRequest request) {
        StressEvent entity = repository.findById(request.getId()).orElse(new StressEvent());
        entity.setId(request.getId());
        entity.setUserId(userId);
        entity.setTimestamp(Instant.ofEpochMilli(request.getTimestamp()));
        entity.setSource(request.getSource());
        entity.setStressScore(request.getStressScore());
        entity.setTriggerContext(request.getTriggerContext());
        entity.setResponseTier(request.getResponseTier());
        entity.setResolutionMethod(request.getResolutionMethod());
        entity.setResolved(request.isResolved());

        StressEvent saved = repository.save(entity);
        return StressEventResponse.fromEntity(saved);
    }

    // New — flips resolved + resolutionMethod once a coping tool is
    // completed, without needing the whole event resent. Ownership-checked:
    // 404 (not 403) if the event belongs to a different user, so we don't
    // even reveal that the id exists.
    public StressEventResponse markResolved(String userId, String eventId, String resolutionMethod) {
        StressEvent entity = repository.findById(eventId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Stress event not found"));

        if (!entity.getUserId().equals(userId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Stress event not found");
        }

        entity.setResolved(true);
        entity.setResolutionMethod(resolutionMethod);
        StressEvent saved = repository.save(entity);
        return StressEventResponse.fromEntity(saved);
    }

    public List<StressEventResponse> getForUser(String userId) {
        return repository.findByUserIdOrderByTimestampDesc(userId).stream()
                .map(StressEventResponse::fromEntity)
                .collect(Collectors.toList());
    }

    public StressSummaryResponse getSummary(String userId) {
        Instant sevenDaysAgo = Instant.now().minus(7, ChronoUnit.DAYS);
        Double avg = Optional.ofNullable(
                repository.findAverageScoreSince(userId, sevenDaysAgo)
        ).orElse(0.0);
        long resolved = repository.countByUserIdAndResolvedTrue(userId);
        long total = repository.countByUserId(userId);
        return new StressSummaryResponse(avg, resolved, total);
    }
}