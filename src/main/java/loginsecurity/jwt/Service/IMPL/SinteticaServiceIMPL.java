package loginsecurity.jwt.Service.IMPL;

import loginsecurity.jwt.Entity.Sintetica;
import loginsecurity.jwt.Repository.SinteticaRepositoy;
import loginsecurity.jwt.Repository.UsuarioRepository;
import loginsecurity.jwt.Service.SinteticaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SinteticaServiceIMPL implements SinteticaService {


    private final SinteticaRepositoy sinteticaRepositoy;
    @Override
    public Sintetica saveSintetica(Sintetica sintetica) throws Exception {
        Sintetica sinteticaActu=Sintetica.builder()
                .name(sintetica.getName())
                .id_establecimiento(sintetica.getId_establecimiento())
                .build();

        return sinteticaRepositoy.save(sinteticaActu);
    }

    @Override
    public Sintetica searchSintetica(Integer id) {
        return sinteticaRepositoy.findAllById(id);
    }

    @Override
    public void deleteSintetica(Integer id) {
        sinteticaRepositoy.deleteById(id);
        return;
    }

    @Override
    public List<Sintetica> listarSinteticas() {
        return sinteticaRepositoy.findAll();
    }

    @Override
    public Sintetica actualizarSintetica(Integer id, Sintetica sintetica) {
        Sintetica sinteticaActu=sinteticaRepositoy.findAllById(id);

        sinteticaActu.setName(sintetica.getName());
        sinteticaActu.setId_establecimiento(sintetica.getId_establecimiento());
        return sinteticaRepositoy.save(sinteticaActu);
    }
}
