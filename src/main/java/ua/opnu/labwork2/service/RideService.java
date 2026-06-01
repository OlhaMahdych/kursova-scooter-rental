package ua.opnu.labwork2.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ua.opnu.labwork2.model.*;
import ua.opnu.labwork2.repository.*;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RideService {

    private final RideRepository rideRepository;
    private final UserRepository userRepository;
    private final ScooterRepository scooterRepository;
    private final StationRepository stationRepository;

    public List<Ride> getAll() { return rideRepository.findAll(); }

    public Ride getById(Long id) {
        return rideRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ride not found: " + id));
    }

    public Ride startRide(Long userId, Long scooterId, Long stationId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Scooter scooter = scooterRepository.findById(scooterId)
                .orElseThrow(() -> new RuntimeException("Scooter not found"));
        Station station = stationRepository.findById(stationId)
                .orElseThrow(() -> new RuntimeException("Station not found"));

        scooter.setStatus(ScooterStatus.IN_USE);
        scooterRepository.save(scooter);

        Ride ride = Ride.builder()
                .user(user)
                .scooter(scooter)
                .startStation(station)
                .startTime(LocalDateTime.now())
                .build();
        return rideRepository.save(ride);
    }

    public Ride finishRide(Long rideId, Double distanceKm) {
        Ride ride = getById(rideId);
        ride.setEndTime(LocalDateTime.now());
        ride.setDistanceKm(distanceKm);
        ride.setPrice(distanceKm * 2.5);

        Scooter scooter = ride.getScooter();
        scooter.setStatus(ScooterStatus.AVAILABLE);
        scooterRepository.save(scooter);

        return rideRepository.save(ride);
    }

    public void delete(Long id) { rideRepository.deleteById(id); }

    public List<Ride> getActive() { return rideRepository.findByEndTimeIsNull(); }

    public long countActive() { return rideRepository.findByEndTimeIsNull().size(); }
}