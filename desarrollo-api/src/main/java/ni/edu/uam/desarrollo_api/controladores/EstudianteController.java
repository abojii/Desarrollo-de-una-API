package ni.edu.uam.desarrollo_api.controladores;

import ni.edu.uam.desarrollo_api.modelos.Estudiante;
import ni.edu.uam.desarrollo_api.repository.EstudianteRepo;
import ni.edu.uam.desarrollo_api.servicios.EstudianteService;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EstudianteController {

    private final EstudianteService estudianteService;

    public EstudianteController(EstudianteService estudianteService) {
         this.estudianteService = estudianteService;
    }

    public List<Estudiante> getEstudiantes(){
        return EstudianteService.getEstudiantes();
    }
}
