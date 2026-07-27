package ioc.session15.jwtgeneration.controller;

import ioc.session15.jwtgeneration.dto.request.LoginRequest;
import ioc.session15.jwtgeneration.dto.request.RegisterRequest;
import ioc.session15.jwtgeneration.dto.response.JwtResponse;
import ioc.session15.jwtgeneration.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}