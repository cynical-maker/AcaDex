package co.edu.sena.adso.acadex.modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "asignaturas")
public class Asignatura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_materia")
    private Long id;

    @NotBlank
    @Column(name = "nombre_materia", nullable = false, unique = true, length = 100)
    private String nombreMateria;

    @Column(columnDefinition = "text")
    private String descripcion;

    public Asignatura() {}
    public Asignatura(String nombreMateria, String descripcion) {
        this.nombreMateria = nombreMateria; this.descripcion = descripcion;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombreMateria() { return nombreMateria; }
    public void setNombreMateria(String nombreMateria) { this.nombreMateria = nombreMateria; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
