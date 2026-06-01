package ua.opnu.labwork2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.opnu.labwork2.model.Scooter;

import java.util.List;

public interface ScooterRepository extends JpaRepository<Scooter, Long> {
    List<Scooter> findByStationId(Long stationId);
    List<Scooter> findByModelContainingIgnoreCase(String model);
    long countByCategoriesId(Long categoryId);
}