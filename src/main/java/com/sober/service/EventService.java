package com.sober.service;

import com.sober.model.Event;
import com.sober.model.User;
import com.sober.repository.EventRepository;
import com.sober.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;
    private final UserRepository userRepository;

    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public List<Event> getUpcomingEvents() {
        return eventRepository
                .findByEventDateAfterOrderByEventDateAsc(LocalDateTime.now());
    }

    public List<Event> getEventsByType(Event.EventType type) {
        return eventRepository.findByEventTypeOrderByEventDateAsc(type);
    }

    public Event getEventById(String id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));
    }

    @Transactional
    public Event createEvent(Event event) {
        event.setOrganizer(getCurrentUser());
        return eventRepository.save(event);
    }

    @Transactional
    public String rsvpEvent(String eventId) {
        User user = getCurrentUser();
        Event event = getEventById(eventId);
        if (event.getMaxAttendees() > 0 &&
                event.getRsvpCount() >= event.getMaxAttendees()) {
            throw new RuntimeException("Event is fully booked");
        }
        boolean added = event.getRsvpUsers().add(user);
        eventRepository.save(event);
        return added ? "RSVP confirmed" : "Already RSVPd";
    }

    @Transactional
    public String cancelRsvp(String eventId) {
        User user = getCurrentUser();
        Event event = getEventById(eventId);
        event.getRsvpUsers().remove(user);
        eventRepository.save(event);
        return "RSVP cancelled";
    }

    public List<Event> getMyRsvps() {
        return eventRepository.findEventsByRsvpUser(getCurrentUser().getId());
    }
}