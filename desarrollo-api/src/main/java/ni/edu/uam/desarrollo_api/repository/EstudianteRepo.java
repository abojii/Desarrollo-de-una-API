package ni.edu.uam.desarrollo_api.repository;

import ni.edu.uam.desarrollo_api.modelos.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstudianteRepo extends JpaRepository<Estudiante,Long> {

}
