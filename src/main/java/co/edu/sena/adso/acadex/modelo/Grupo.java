package co.edu.sena.adso.acadex.modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "grupos")
public class Grupo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_grupo")
    private Long id;

    @NotBlank
    @Column(name = "codigo_ficha", nullable = false, unique = true, length = 20)
    private String codigoFicha;

    @NotBlank
    @Column(name = "nombre_grupo", nullable = false, length = 100)
    private String nombreGrupo;

    public Grupo() {}
    public Grupo(String codigoFicha, String nombreGrupo) {
        this.codigoFicha = codigoFicha; this.nombreGrupo = nombreGrupo;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCodigoFicha() { return codigoFicha; }
    public void setCodigoFicha(String codigoFicha) { this.codigoFicha = codigoFicha; }
    public String getNombreGrupo() { return nombreGrupo; }
    public void setNombreGrupo(String nombreGrupo) { this.nombreGrupo = nombreGrupo; }
}
