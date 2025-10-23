package loginsecurity.jwt.Service.IMPL;

import loginsecurity.jwt.Entity.Usuario;
import loginsecurity.jwt.Entity.UsuarioRol;
import loginsecurity.jwt.Repository.RolRepository;
import loginsecurity.jwt.Repository.UsuarioRepository;
import loginsecurity.jwt.Service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class UsuarioServiceIMPL implements UsuarioService {
    private  final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final RolRepository rolRepository;



    public Usuario saveUser(Usuario usuario, Set<UsuarioRol> usuarioRoles) throws Exception{

        Usuario usuarioLocal = usuarioRepository.findByUsername(usuario.getUsername());
        if(usuarioLocal != null){
            System.out.println("El usuario ya existe");
            throw new Exception("El usuario ya esta presente");
        }
        else{
            for(UsuarioRol usuarioRol:usuarioRoles){
                rolRepository.save(usuarioRol.getRol());
            }
            usuario.setPassword(passwordEncoder.encode( usuario.getPassword()));
            usuario.getUsuarioRoles().addAll(usuarioRoles);
            usuarioLocal = usuarioRepository.save(usuario);
        }
        return usuarioLocal;
        /* generar token con los datos del ususario
             AuthResponse.builder()
                    .token(jwtServive.getToken(usuario))
                    .build();*/
    }





    @Override
    public Usuario searchUser(String username) {
      return usuarioRepository.findByUsername(username);
    }

    @Override
    public void deleteUser(Integer id) {
         usuarioRepository.deleteById(id);
        return;
    }

    @Override
    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    @Override
    public Usuario actualizarUsuario(String username,Usuario usuario) {
        Usuario usuarioactu=usuarioRepository.findByUsername(username);

        usuarioactu.setName(usuario.getName());
        usuarioactu.setLastname(usuario.getLastname());
        usuarioactu.setCity(usuario.getCity());
        usuarioactu.setEmail(usuario.getEmail());
        usuarioactu.setUsername(usuario.getUsername());
        return usuarioRepository.save(usuario);
    }

    @Override
    public Optional<Usuario> searchUserOptional(String email) {
        return usuarioRepository.findUsuarioByEmail(email);
    }
}
