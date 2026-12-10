package co.edu.sena.adso.acadex.modelo;

import jakarta.persistence.*;
import java.math.BigDecimal;

/** Calificación por tres evidencias + promedio calculado (RF-16 a RF-18). */
@Entity
@Table(name = "calificacion", uniqueConstraints =
    @UniqueConstraint(name = "uk_calificacion", columnNames = {"id_matricula", "id_carga"}))
public class Calificacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_calificacion")
    private Long id;

    @Column(name = "nota_desempenio", precision = 4, scale = 2)
    private BigDecimal notaDesempenio;

    @Column(name = "nota_conocimiento", precision = 4, scale = 2)
    private BigDecimal notaConocimiento;

    @Column(name = "nota_producto", precision = 4, scale = 2)
    private BigDecimal notaProducto;

    @Column(name = "promedio_final", precision = 4, scale = 2)
    private BigDecimal promedioFinal;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_matricula", nullable = false)
    private MatriculaEstudiante matricula;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_carga", nullable = false)
    private CargaAcademica carga;

    protected Calificacion() {}
    public Calificacion(MatriculaEstudiante matricula, CargaAcademica carga) {
        this.matricula = matricula; this.carga = carga;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public BigDecimal getNotaDesempenio() { return notaDesempenio; }
    public void setNotaDesempenio(BigDecimal notaDesempenio) { this.notaDesempenio = notaDesempenio; }
    public BigDecimal getNotaConocimiento() { return notaConocimiento; }
    public void setNotaConocimiento(BigDecimal notaConocimiento) { this.notaConocimiento = notaConocimiento; }
    public BigDecimal getNotaProducto() { return notaProducto; }
    public void setNotaProducto(BigDecimal notaProducto) { this.notaProducto = notaProducto; }
    public BigDecimal getPromedioFinal() { return promedioFinal; }
    public void setPromedioFinal(BigDecimal promedioFinal) { this.promedioFinal = promedioFinal; }
    public MatriculaEstudiante getMatricula() { return matricula; }
    public void setMatricula(MatriculaEstudiante matricula) { this.matricula = matricula; }
    public CargaAcademica getCarga() { return carga; }
    public void setCarga(CargaAcademica carga) { this.carga = carga; }
}
