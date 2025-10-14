package com.dsbd.project.repository;

import com.dsbd.project.entity.Trip;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TripRepository extends JpaRepository<Trip, Integer> {

    List<Trip> findByOriginIgnoreCaseAndDestinationIgnoreCase(String origin, String destination);

    List<Trip> findByOriginIgnoreCase(String origin);

    List<Trip> findByDestinationIgnoreCase(String destination);
}