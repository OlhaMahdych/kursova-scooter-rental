package ua.opnu.labwork2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ua.opnu.labwork2.model.ScooterCategory;

public interface ScooterCategoryRepository extends JpaRepository<ScooterCategory, Long> {}