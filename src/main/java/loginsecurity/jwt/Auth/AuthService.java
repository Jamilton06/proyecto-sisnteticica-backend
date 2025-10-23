package loginsecurity.jwt.Auth;

import loginsecurity.jwt.Repository.UsuarioRepository;
import loginsecurity.jwt.Jwt.JwtService;

import loginsecurity.jwt.Service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor //inicializar las variables  o los llamados de servicios similar a Autowire
public class AuthService {

    private  final UsuarioRepository usuarioRepository;
    private  final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private final UsuarioService usuarioService;
    public AuthResponse login(LoginRequest loginRequest) {
        UserDetails userDetails =  this.usuarioService.searchUser(loginRequest.getUsername());
        
       // authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(userDetails.getUsername(),userDetails.getPassword()));
        String token=jwtService.getToken(userDetails);

        return AuthResponse.builder()
                .token(token)
                .build();
    }

}
