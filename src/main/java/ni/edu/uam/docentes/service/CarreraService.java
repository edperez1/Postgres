package ni.edu.uam.docentes.service;

import ni.edu.uam.docentes.models.Carreras;
import org.springframework.stereotype.Service;
import ni.edu.uam.docentes.repository.CarreraRepository; // Ensure this import matches your project structure

import java.util.List;
import java.util.Optional;

@Service
public class CarreraService { // Renamed for clarity

    private final CarreraRepository repository;

    public CarreraService(CarreraRepository repository) {
        this.repository = repository;
    }

    // 1. Get all records
    public List<Carreras> findAll() {
        return repository.findAll();
    }

    // 2. Find a specific record by ID
    public Optional<Carreras> findById(Long id) {
        return repository.findById(id);
    }

    // 3. Save or Update a record
    public Carreras save(Carreras carrera) {
        return repository.save(carrera);
    }

    // 4. Delete a record
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}