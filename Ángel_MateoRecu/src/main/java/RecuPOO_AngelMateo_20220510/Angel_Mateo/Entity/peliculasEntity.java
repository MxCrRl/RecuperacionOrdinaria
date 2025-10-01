package RecuPOO_AngelMateo_20220510.Angel_Mateo.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Table (name = "PELICULAS")
@EqualsAndHashCode @Getter @Setter @ToString
public class peliculasEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_peliculas")
    @SequenceGenerator(name = "seq_peliculas_id", sequenceName = "seq_peliculas", allocationSize = 1)
    @Column (name = "ID")
    private Long ID;

    @Column(name = "TITULO")
    private String titulo;
    @Column(name = "DIRECTOR")
    private String director;
    @Column(name = "ANIO")
    private String anio;
    @Column(name = "GENERO")
    private String genero;
    @Column(name = "DURACION")
    private String duracion_minutos;
    @Column(name = "PUNTUACION")
    private String puntuacion;
}
