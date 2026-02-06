package com.eventostec.api.domain.event;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;

public interface EventRepository {
  List<Event> findAll();
  Optional<Event> findById(UUID id);
  Event save(Event event);
  void deleteById(UUID id);

  Page<EventAddressProjection> findUpcomingEvents(int page, int size);
  Page<EventAddressProjection> findFilteredEvents(String city, String uf, Date startDate, Date endDate, int page, int size);
  List<EventAddressProjection> findEventsByTitle(String title);
}
