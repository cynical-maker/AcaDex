package co.edu.sena.adso.acadex.modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

@Entity
@Table(name = "foro")
public class Foro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_foro")
    private Long id;

    @NotBlank
    @Column(nullable = false, length = 150)
    private String titulo;

    @Column(columnDefinition = "text")
    private String descripcion;

    @Column(name = "fecha_limite", nullable = false)
    private LocalDateTime fechaLimite;

    @Column(nullable = false)
    private boolean cerrado = false;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_carga", nullable = false)
    private CargaAcademica carga;

    protected Foro() {}
    public Foro(String titulo, String descripcion, LocalDateTime fechaLimite, CargaAcademica carga) {
        this.titulo = titulo; this.descripcion = descripcion;
        this.fechaLimite = fechaLimite; this.carga = carga;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public LocalDateTime getFechaLimite() { return fechaLimite; }
    public void setFechaLimite(LocalDateTime fechaLimite) { this.fechaLimite = fechaLimite; }
    public boolean isCerrado() { return cerrado; }
    public void setCerrado(boolean cerrado) { this.cerrado = cerrado; }
    public CargaAcademica getCarga() { return carga; }
    public void setCarga(CargaAcademica carga) { this.carga = carga; }
}
