package ua.opnu.labwork2.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ua.opnu.labwork2.model.Scooter;
import ua.opnu.labwork2.model.Station;
import ua.opnu.labwork2.repository.ScooterRepository;
import ua.opnu.labwork2.repository.StationRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StationService {

    private final StationRepository stationRepository;
    private final ScooterRepository scooterRepository;

    public List<Station> getAll() { return stationRepository.findAll(); }

    public Station getById(Long id) {
        return stationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Station not found: " + id));
    }

    public Station create(Station station) { return stationRepository.save(station); }

    public Station update(Long id, Station updated) {
        Station station = getById(id);
        station.setName(updated.getName());
        station.setCity(updated.getCity());
        station.setCapacity(updated.getCapacity());
        return stationRepository.save(station);
    }

    public void delete(Long id) { stationRepository.deleteById(id); }

    public List<Scooter> getScootersByStation(Long stationId) {
        return scooterRepository.findByStationId(stationId);
    }

    public List<Station> search(String query) {
        return stationRepository.findByNameContainingIgnoreCaseOrCityContainingIgnoreCase(query, query);
    }

    public List<Object[]> getWorkload() {
        return stationRepository.findAll().stream()
                .map(s -> new Object[]{
                        s.getName(),
                        s.getCity(),
                        scooterRepository.findByStationId(s.getId()).size(),
                        s.getCapacity()
                }).toList();
    }
}