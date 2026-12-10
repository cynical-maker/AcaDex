package co.edu.sena.adso.acadex.modelo;

import jakarta.persistence.*;

/** Matrícula de un estudiante en un grupo (RF-11). */
@Entity
@Table(name = "matricula_estudiante", uniqueConstraints =
    @UniqueConstraint(name = "uk_matricula", columnNames = {"id_estudiante", "id_grupo"}))
public class MatriculaEstudiante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_matricula")
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_estudiante", nullable = false)
    private Usuario estudiante;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_grupo", nullable = false)
    private Grupo grupo;

    protected MatriculaEstudiante() {}
    public MatriculaEstudiante(Usuario estudiante, Grupo grupo) {
        this.estudiante = estudiante; this.grupo = grupo;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Usuario getEstudiante() { return estudiante; }
    public void setEstudiante(Usuario estudiante) { this.estudiante = estudiante; }
    public Grupo getGrupo() { return grupo; }
    public void setGrupo(Grupo grupo) { this.grupo = grupo; }
}
