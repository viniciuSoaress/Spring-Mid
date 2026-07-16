package authenticationSimple.service;

import authenticationSimple.config.security.TokenService;
import authenticationSimple.domain.user.User;
import authenticationSimple.domain.user.dtos.AuthenticationDTO;
import authenticationSimple.domain.user.dtos.LoginResponseDTO;
import authenticationSimple.domain.user.dtos.RegisterDTO;
import authenticationSimple.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final TokenService tokenService;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, TokenService tokenService, AuthenticationManager authenticationManager, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.tokenService = tokenService;
        this.authenticationManager = authenticationManager;
        this.passwordEncoder = passwordEncoder;
    }

    public void register(RegisterDTO data){
        if(this.userRepository.findByLogin(data.login()) != null)
            throw new IllegalArgumentException("login is usage!");
        User user = new User();
        user.setLogin(data.login());
        user.setPassword(passwordEncoder.encode(data.password()));
        user.setRole(data.role());

        this.userRepository.save(user);
    }

    public LoginResponseDTO login(AuthenticationDTO data){
        UsernamePasswordAuthenticationToken usernamePassword =
                new UsernamePasswordAuthenticationToken(data.login(), data.password());
        Authentication auth = this.authenticationManager.authenticate(usernamePassword);
        String token = this.tokenService.generateToken((User) auth.getPrincipal());

        return new LoginResponseDTO(token);
    }
}
