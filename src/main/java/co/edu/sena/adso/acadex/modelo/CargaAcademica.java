package co.edu.sena.adso.acadex.modelo;

import jakarta.persistence.*;

/** Asignación instructor + materia + grupo (RF-12). */
@Entity
@Table(name = "carga_academica", uniqueConstraints =
    @UniqueConstraint(name = "uk_carga", columnNames = {"id_instructor", "id_materia", "id_grupo"}))
public class CargaAcademica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_carga")
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_instructor", nullable = false)
    private Usuario instructor;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_materia", nullable = false)
    private Asignatura materia;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_grupo", nullable = false)
    private Grupo grupo;

    protected CargaAcademica() {}
    public CargaAcademica(Usuario instructor, Asignatura materia, Grupo grupo) {
        this.instructor = instructor; this.materia = materia; this.grupo = grupo;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Usuario getInstructor() { return instructor; }
    public void setInstructor(Usuario instructor) { this.instructor = instructor; }
    public Asignatura getMateria() { return materia; }
    public void setMateria(Asignatura materia) { this.materia = materia; }
    public Grupo getGrupo() { return grupo; }
    public void setGrupo(Grupo grupo) { this.grupo = grupo; }
}
