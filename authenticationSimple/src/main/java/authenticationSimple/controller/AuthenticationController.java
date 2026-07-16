package authenticationSimple.controller;

import authenticationSimple.domain.user.dtos.AuthenticationDTO;
import authenticationSimple.domain.user.dtos.LoginResponseDTO;
import authenticationSimple.domain.user.dtos.RegisterDTO;
import authenticationSimple.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {

    private final UserService userService;

    public AuthenticationController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity register(@RequestBody @Validated RegisterDTO body){
        this.userService.register(body);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody @Validated AuthenticationDTO body){
        return ResponseEntity.ok(this.userService.login(body));
    }
}
