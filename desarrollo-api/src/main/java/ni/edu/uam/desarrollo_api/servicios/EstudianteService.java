package ni.edu.uam.desarrollo_api.servicios;

import ni.edu.uam.desarrollo_api.modelos.Estudiante;
import ni.edu.uam.desarrollo_api.repository.EstudianteRepo;

import java.util.List;

public class EstudianteService {

    private final EstudianteRepo estudianteRepo;

    public EstudianteService(EstudianteRepo estudianteRepo) {
        this.estudianteRepo = estudianteRepo;
    }

    public List<Estudiante> getEstudiantes() {
        return estudianteRepo.findAll();
    }

    public Estudiante getEstudianteById(Long id) {
        return estudianteRepo.findById(id).orElse(null);
    }

    public Estudiante saveEstudiante(Estudiante estudiante) {
        return estudianteRepo.save(estudiante);
    }

    public void deleteEstudiante(Long id) {
        estudianteRepo.deleteById(id);
    }


}
