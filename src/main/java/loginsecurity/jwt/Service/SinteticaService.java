package loginsecurity.jwt.Service;

import loginsecurity.jwt.Entity.Sintetica;



import java.util.List;



public interface SinteticaService {

    public Sintetica saveSintetica(Sintetica sintetica) throws Exception;

    public Sintetica searchSintetica(Integer id);

    public void deleteSintetica(Integer id);

    public List<Sintetica> listarSinteticas();

    public Sintetica actualizarSintetica(Integer id,Sintetica sintetica);

}
