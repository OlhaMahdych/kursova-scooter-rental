package ua.opnu.labwork2.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ua.opnu.labwork2.model.ScooterCategory;
import ua.opnu.labwork2.repository.ScooterCategoryRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ScooterCategoryService {

    private final ScooterCategoryRepository repository;

    public List<ScooterCategory> getAll() { return repository.findAll(); }

    public ScooterCategory getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found: " + id));
    }

    public ScooterCategory create(ScooterCategory category) { return repository.save(category); }

    public void delete(Long id) { repository.deleteById(id); }
}