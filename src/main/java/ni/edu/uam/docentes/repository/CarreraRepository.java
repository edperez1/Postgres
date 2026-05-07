package ni.edu.uam.docentes.repository;

import ni.edu.uam.docentes.models.Carreras;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarreraRepository extends JpaRepository<Carreras, Long> {

    // Aquí ya tienes heredados:
    // findAll()
    // findById(Long id)
    // save(Carreras carrera)
    // deleteById(Long id)

    // Si necesitas buscar por un campo específico (ejemplo: por nombre),
    // podrías agregar esto:
    // Optional<Carreras> findByNombre(String nombre);
}