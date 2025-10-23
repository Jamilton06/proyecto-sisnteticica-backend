package loginsecurity.jwt.Repository;

import loginsecurity.jwt.Entity.Sintetica;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SinteticaRepositoy  extends JpaRepository<Sintetica, Integer> {


    public Sintetica findAllById(Integer id);
}
