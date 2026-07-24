package com.sober.repository;

import com.sober.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<Event, String> {

    List<Event> findByEventDateAfterOrderByEventDateAsc(LocalDateTime date);

    List<Event> findByEventTypeOrderByEventDateAsc(Event.EventType eventType);

    @Query("SELECT e FROM Event e WHERE e.eventDate BETWEEN :start AND :end ORDER BY e.eventDate ASC")
    List<Event> findEventsBetween(LocalDateTime start, LocalDateTime end);

    @Query("SELECT e FROM Event e JOIN e.rsvpUsers u WHERE u.id = :userId ORDER BY e.eventDate ASC")
    List<Event> findEventsByRsvpUser(String userId);

    List<Event> findByOrganizerIdOrderByEventDateDesc(String organizerId);
}