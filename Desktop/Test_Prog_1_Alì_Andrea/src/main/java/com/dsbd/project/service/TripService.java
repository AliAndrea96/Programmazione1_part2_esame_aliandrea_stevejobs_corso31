package com.dsbd.project.service;

import com.dsbd.project.entity.Trip;
import com.dsbd.project.repository.TripRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TripService {

    @Autowired
    private TripRepository tripRepository;

    public Trip addTrip(Trip trip) {
        return tripRepository.save(trip);
    }

    public List<Trip> searchTrips(String origin, String destination) {
        boolean hasOrigin = origin != null && !origin.isBlank();
        boolean hasDestination = destination != null && !destination.isBlank();

        if (hasOrigin && hasDestination) {
            return tripRepository.findByOriginIgnoreCaseAndDestinationIgnoreCase(origin, destination);
        }
        if (hasOrigin) {
            return tripRepository.findByOriginIgnoreCase(origin);
        }
        if (hasDestination) {
            return tripRepository.findByDestinationIgnoreCase(destination);
        }
        return tripRepository.findAll();
    }

    public Optional<Trip> findById(Integer id) {
        return tripRepository.findById(id);
    }
}