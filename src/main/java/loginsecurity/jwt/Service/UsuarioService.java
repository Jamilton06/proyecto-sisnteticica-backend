package loginsecurity.jwt.Service;

import loginsecurity.jwt.Entity.Usuario;
import loginsecurity.jwt.Entity.UsuarioRol;

import java.util.List;
import java.util.Optional;
import java.util.Set;


public interface UsuarioService {

   public Usuario saveUser(Usuario usuario,Set<UsuarioRol> usuarioRoles) throws Exception;

   public Usuario searchUser(String username);

   public void deleteUser(Integer id);

   public List<Usuario> listarUsuarios();

   public Usuario actualizarUsuario(String username,Usuario usuario);

   public Optional<Usuario> searchUserOptional(String email);
   
}
