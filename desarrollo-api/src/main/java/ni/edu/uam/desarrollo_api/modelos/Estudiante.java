package ni.edu.uam.desarrollo_api.modelos;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="estudiantes")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Estudiante {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name = "id_estudiante")
    private Long id;

    @Column(name = "nombre_estudiante", nullable = false, length = 100)
    private String nombre;

    @Column(name = "apellido_estudiante", nullable = false, length = 100)
    private String apellido;

    @Column(name = "email_estudiante", nullable = false, length = 100)
    private String email;


}
