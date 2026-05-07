package ni.edu.uam.docentes.carrera; // Suggest changing package name to .controller

import ni.edu.uam.docentes.models.Carreras;
import ni.edu.uam.docentes.service.CarreraService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/carreras") // Added a base path for the API
public class CarreraController {

    private final CarreraService carreraService;

    public CarreraController(CarreraService carreraService) {
        this.carreraService = carreraService;
    }

    // 1. Get all careers
    @GetMapping
    public List<Carreras> getAll() {
        return carreraService.findAll();
    }

    // 2. Find by ID (using PathVariable)
    @GetMapping("/{id}")
    public Carreras findById(@PathVariable Long id) {
        return carreraService.findById(id)
                .orElseThrow(() -> new RuntimeException("Carrera no encontrada con id: " + id));
    }

    // 3. Create a new career
    @PostMapping
    public Carreras create(@RequestBody Carreras carrera) {
        return carreraService.save(carrera);
    }

    // 4. Update/Edit an existing career
    @PutMapping("/{id}")
    public Carreras update(@PathVariable Long id, @RequestBody Carreras carrera) {
        // We set the ID to ensure we update the existing record rather than creating a new one
        carrera.setId(id);
        return carreraService.save(carrera);
    }

    // 5. Delete a career
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        carreraService.deleteById(id);
    }
}