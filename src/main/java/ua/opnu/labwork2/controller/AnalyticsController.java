package ua.opnu.labwork2.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ua.opnu.labwork2.service.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/analytics")
@RequiredArgsConstructor
public class AnalyticsController {

    private final ScooterService scooterService;
    private final UserService userService;
    private final RideService rideService;
    private final StationService stationService;

    @GetMapping("/scooters/count")
    public long scooterCount() { return scooterService.count(); }

    @GetMapping("/users/count")
    public long userCount() { return userService.count(); }

    @GetMapping("/rides/active")
    public long activeRides() { return rideService.countActive(); }

    @GetMapping("/scooters/by-category")
    public Map<String, Long> scootersByCategory() { return scooterService.countByCategory(); }

    @GetMapping("/stations/workload")
    public List<Object[]> stationsWorkload() { return stationService.getWorkload(); }
}