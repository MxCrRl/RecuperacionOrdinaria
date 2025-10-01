package RecuPOO_AngelMateo_20220510.Angel_Mateo.Controller;

import RecuPOO_AngelMateo_20220510.Angel_Mateo.DTO.peliculasDTO;
import RecuPOO_AngelMateo_20220510.Angel_Mateo.Service.peliculasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class peliculasController {

    @Autowired
    private peliculasService acceso;

    @GetMapping("/peliculas")
    public List<peliculasDTO> dtosPeliculas(){
        return acceso.getAllUsers();
    }
}
