package RecuPOO_AngelMateo_20220510.Angel_Mateo.Service;

import RecuPOO_AngelMateo_20220510.Angel_Mateo.DTO.peliculasDTO;
import RecuPOO_AngelMateo_20220510.Angel_Mateo.Entity.peliculasEntity;
import RecuPOO_AngelMateo_20220510.Angel_Mateo.Repository.peliculasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collector;

@Service
public class peliculasService {
    @Autowired
    private peliculasRepository repo;

    public List<peliculasDTO> getAllUsers(){
        List<peliculasEntity> peliculas = repo.findAll();
        return peliculas.stream().map(this::convertirApeliculasDTO).collect(Collector.toList());
    }

    private Object convertirApeliculasDTO(peliculasEntity peliculas) {
        peliculasDTO dto = new peliculasDTO();
        dto.setId(peliculas.getId);
        dto.setTitulo(peliculas.getTitulo);
        dto.setDirector(peliculas.getDirector);
        dto.setAnio(peliculas.getAnio);
        dto.setGenero(peliculas.getGenero);
        dto.setDuracion_Minutos(peliculas.getTitulo);
        dto.Puntuacion(peliculas.getPuntuacion);

        return dto;
    }
}
