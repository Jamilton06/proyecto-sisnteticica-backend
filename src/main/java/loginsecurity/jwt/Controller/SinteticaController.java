package loginsecurity.jwt.Controller;

import loginsecurity.jwt.Entity.Sintetica;
import loginsecurity.jwt.Service.IMPL.SinteticaServiceIMPL;
import loginsecurity.jwt.Service.SinteticaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/sintetica")
@RequiredArgsConstructor
public class SinteticaController {

    private final SinteticaService sinteticaService;

    @PostMapping(value = "/")
    public Sintetica saveSintetica(@RequestBody Sintetica sintetica) throws Exception{
        return sinteticaService.saveSintetica(sintetica);
    }

    @GetMapping(value = "/")
    public List<Sintetica> listSinteticas(){
        return sinteticaService.listarSinteticas();
    }

    @GetMapping(value = "{id}")
    public Sintetica getSintetica(@PathVariable Integer id){
        return sinteticaService.searchSintetica(id);
    }

    @PutMapping(value = "{id}")
    public Sintetica updateSintetica(@PathVariable("id") Integer id, @RequestBody Sintetica sintetica){
        return sinteticaService.actualizarSintetica(id,sintetica);
    }

    @DeleteMapping(value = "{id}")
    public void deleteSintetica(@PathVariable("id") Integer id){
        sinteticaService.deleteSintetica(id);
        return;
    }

}
