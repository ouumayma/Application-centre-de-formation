package com.example.ProjetDs.Controller.Api;

import com.example.ProjetDs.Dto.AuthResponse;
import com.example.ProjetDs.Dto.LoginRequest;
import com.example.ProjetDs.Dto.RegisterRequest;
import com.example.ProjetDs.Service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {

        AuthResponse authResponse = authService.login(request);

        ResponseCookie cookie = ResponseCookie.from("jwt", authResponse.getToken())
                .httpOnly(true)
                .secure(false) // true en prod HTTPS
                .path("/")
                .sameSite("Lax")
                .maxAge(24 * 60 * 60)
                .build();

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body(
                        // OPTIONNEL : infos utilisateur sans token
                        new AuthResponse(
                                null,
                                authResponse.getId(),
                                authResponse.getUsername(),
                                authResponse.getEmail(),
                                authResponse.getRole(),
                                authResponse.getNom(),
                                authResponse.getPrenom()
                        )
                );
    }


    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }
}