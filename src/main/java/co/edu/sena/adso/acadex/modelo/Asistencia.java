package co.edu.sena.adso.acadex.modelo;

import jakarta.persistence.*;
import java.time.LocalDate;

/** Registro de asistencia por estudiante, carga y fecha (RF-13). */
@Entity
@Table(name = "asistencia", uniqueConstraints =
    @UniqueConstraint(name = "uk_asistencia", columnNames = {"id_matricula", "id_carga", "fecha"}))
public class Asistencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_asistencia")
    private Long id;

    @Column(nullable = false)
    private LocalDate fecha;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private EstadoAsistencia estado;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_matricula", nullable = false)
    private MatriculaEstudiante matricula;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_carga", nullable = false)
    private CargaAcademica carga;

    protected Asistencia() {}
    public Asistencia(LocalDate fecha, EstadoAsistencia estado,
                      MatriculaEstudiante matricula, CargaAcademica carga) {
        this.fecha = fecha; this.estado = estado; this.matricula = matricula; this.carga = carga;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public EstadoAsistencia getEstado() { return estado; }
    public void setEstado(EstadoAsistencia estado) { this.estado = estado; }
    public MatriculaEstudiante getMatricula() { return matricula; }
    public void setMatricula(MatriculaEstudiante matricula) { this.matricula = matricula; }
    public CargaAcademica getCarga() { return carga; }
    public void setCarga(CargaAcademica carga) { this.carga = carga; }
}
