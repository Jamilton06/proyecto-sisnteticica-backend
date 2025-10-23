package loginsecurity.jwt.Controller;

import loginsecurity.jwt.Entity.Usuario;
import loginsecurity.jwt.Service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;


    ///Registrar usuario no esta en el controlador por que este en el Controlador de Auth que esta sin seguridad de autenticacion

    @GetMapping(value = "{username}")
    public Usuario getUser(@PathVariable("username") String username){
        return usuarioService.searchUser(username);
    }

    @GetMapping(value = "/")
    public List<Usuario> listUser(){
        return usuarioService.listarUsuarios();
    }

    @PutMapping(value = "{username}")
    public Usuario updateUser(@PathVariable("username") String username, @RequestBody  Usuario usuario){
        return usuarioService.actualizarUsuario(username,usuario);
    }

    @DeleteMapping(value = "{username}")
    public void deleteuser(@PathVariable("username") Integer id){
        usuarioService.deleteUser(id);
        return ;
    }
    @GetMapping(value = "optional/{email}")
    public Optional<Usuario> getUserOptional(@PathVariable("email") String email){
        return usuarioService.searchUserOptional(email);
    }

}
