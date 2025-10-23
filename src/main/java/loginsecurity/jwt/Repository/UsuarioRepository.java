package loginsecurity.jwt.Repository;

import loginsecurity.jwt.Entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository  extends JpaRepository<Usuario,Integer> {

    //creacion de metodos especificos
    public Usuario findByUsername(String username);

    Optional<Usuario> findUsuarioByEmail(String email);

    }
