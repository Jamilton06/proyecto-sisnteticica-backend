package loginsecurity.jwt.Auth;
//esta clase nos sirve para dar la respuesta en caso de registro o de autenticacion

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data //sirve para crear los get y set automaticamente para no tener tanto codigo
@Builder // contruuir los objetos
@AllArgsConstructor //
@NoArgsConstructor //contruir los contructores automaticamente
public class AuthResponse {
    String token;
}