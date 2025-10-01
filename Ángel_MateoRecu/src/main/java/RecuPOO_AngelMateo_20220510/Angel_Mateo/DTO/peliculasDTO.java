package RecuPOO_AngelMateo_20220510.Angel_Mateo.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString @EqualsAndHashCode
@Getter @Setter
public class peliculasDTO {
    private Long id;

    @NotBlank (message = "El Titulo es obligatorio")
    private String Titulo;

    @NotBlank
    private String Director;

    @NotBlank (message = "Ingrese un año valido")
    private String Anio;

    @NotBlank (message = "Ingrese un genero valido")
    private String Genero;

    @NotBlank
    private String Duracion_Minutos;

    @NotBlank
    private String Puntuacion;

    public void set(long id) {
    }
}
