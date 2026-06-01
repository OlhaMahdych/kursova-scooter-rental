package ua.opnu.labwork2.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ua.opnu.labwork2.model.*;
import ua.opnu.labwork2.service.*;

import java.util.List;

@RestController
@RequestMapping("/search")
@RequiredArgsConstructor
public class SearchController {

    private final ScooterService scooterService;
    private final UserService userService;
    private final StationService stationService;

    @GetMapping("/scooters")
    public List<Scooter> searchScooters(@RequestParam String query) {
        return scooterService.search(query);
    }

    @GetMapping("/users")
    public List<User> searchUsers(@RequestParam String query) {
        return userService.search(query);
    }

    @GetMapping("/stations")
    public List<Station> searchStations(@RequestParam String query) {
        return stationService.search(query);
    }
}