package loginsecurity.jwt.Auth;
import loginsecurity.jwt.Entity.Rol;
import loginsecurity.jwt.Entity.Usuario;
import loginsecurity.jwt.Entity.UsuarioRol;
import loginsecurity.jwt.Jwt.JwtService;
import loginsecurity.jwt.Service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final UsuarioService usuarioService;

    private  final JwtService jwtService;


    private final  AuthenticationManager authenticationManager;

    @PostMapping(value = "login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) throws Exception {
         //autenticar(loginRequest.getUsername(),loginRequest.getPassword());
        return ResponseEntity.ok(usuarioService.searchUser(loginRequest.getUsername()));
    }
    


    @PostMapping(value = "register")
    public Usuario register(@RequestBody Usuario usuario) throws Exception {

        usuario.setPerfil("foto.png");

        Rol rol = new Rol();
        rol.setRolId(2L);
        rol.setRolNombre("NORMAL");

        Set<UsuarioRol> usuariosRoles = new HashSet<>();
        UsuarioRol usuarioRol = new UsuarioRol();
        usuarioRol.setRol(rol);
        usuarioRol.setUsuario(usuario);
        usuariosRoles.add(usuarioRol);


      return usuarioService.saveUser(usuario, usuariosRoles);
    }

}