package ua.opnu.labwork2.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ua.opnu.labwork2.model.Scooter;
import ua.opnu.labwork2.model.ScooterCategory;
import ua.opnu.labwork2.repository.ScooterCategoryRepository;
import ua.opnu.labwork2.repository.ScooterRepository;
import ua.opnu.labwork2.repository.StationRepository;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ScooterService {

    private final ScooterRepository scooterRepository;
    private final ScooterCategoryRepository categoryRepository;
    private final StationRepository stationRepository;

    public List<Scooter> getAll() { return scooterRepository.findAll(); }

    public Scooter getById(Long id) {
        return scooterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Scooter not found: " + id));
    }

    public Scooter create(Scooter scooter) { return scooterRepository.save(scooter); }

    public Scooter update(Long id, Scooter updated) {
        Scooter scooter = getById(id);
        scooter.setModel(updated.getModel());
        scooter.setStatus(updated.getStatus());
        scooter.setBatteryLevel(updated.getBatteryLevel());
        return scooterRepository.save(scooter);
    }

    public void delete(Long id) { scooterRepository.deleteById(id); }

    public List<Scooter> getByStation(Long stationId) {
        return scooterRepository.findByStationId(stationId);
    }

    public Scooter addCategory(Long scooterId, Long categoryId) {
        Scooter scooter = getById(scooterId);
        ScooterCategory category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found: " + categoryId));
        scooter.getCategories().add(category);
        return scooterRepository.save(scooter);
    }

    public Scooter removeCategory(Long scooterId, Long categoryId) {
        Scooter scooter = getById(scooterId);
        scooter.getCategories().removeIf(c -> c.getId().equals(categoryId));
        return scooterRepository.save(scooter);
    }

    public List<Scooter> search(String query) {
        return scooterRepository.findByModelContainingIgnoreCase(query);
    }

    public long count() { return scooterRepository.count(); }

    public Map<String, Long> countByCategory() {
        return categoryRepository.findAll().stream()
                .collect(Collectors.toMap(
                        ScooterCategory::getName,
                        cat -> scooterRepository.countByCategoriesId(cat.getId())
                ));
    }
}