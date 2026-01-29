package com.example.ProjetDs.Service;

import com.example.ProjetDs.Config.JwtUtil;
import com.example.ProjetDs.Dto.AuthResponse;
import com.example.ProjetDs.Dto.LoginRequest;
import com.example.ProjetDs.Dto.RegisterRequest;
import com.example.ProjetDs.Entity.Etudiant;
import com.example.ProjetDs.Entity.Formateur;
import com.example.ProjetDs.Entity.User;
import com.example.ProjetDs.Repository.EtudiantRepository;
import com.example.ProjetDs.Repository.FormateurRepository;
import com.example.ProjetDs.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final EtudiantRepository etudiantRepository;
    private final FormateurRepository formateurRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = jwtUtil.generateToken(user);

        return new AuthResponse(
                token,
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole().name(),
                user.getNom(),
                user.getPrenom()
        );
    }

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEmail(request.getEmail());
        user.setNom(request.getNom());
        user.setPrenom(request.getPrenom());
        user.setRole(User.Role.valueOf(request.getRole()));
        user.setEnabled(true);

        user = userRepository.save(user);

        // Créer l'entité correspondante selon le rôle
        if (user.getRole() == User.Role.ETUDIANT) {
            Etudiant etudiant = new Etudiant();
            etudiant.setNom(request.getNom());
            etudiant.setPrenom(request.getPrenom());
            etudiant.setEmail(request.getEmail());
            etudiant.setUser(user);
            etudiantRepository.save(etudiant);
        } else if (user.getRole() == User.Role.FORMATEUR) {
            Formateur formateur = new Formateur();
            formateur.setNom(request.getNom());
            formateur.setPrenom(request.getPrenom());
            formateur.setEmail(request.getEmail());
            formateur.setSpecialite("Non spécifié");
            formateur.setUser(user);
            formateurRepository.save(formateur);
        }

        String token = jwtUtil.generateToken(user);

        return new AuthResponse(
                token,
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole().name(),
                user.getNom(),
                user.getPrenom()
        );
    }
    public void updatePassword(User user, String oldPassword, String newPassword) {

        if (newPassword != null && !newPassword.isBlank()) {

            if (oldPassword == null || !passwordEncoder.matches(oldPassword, user.getPassword())) {
                throw new RuntimeException("Ancien mot de passe incorrect");
            }

            user.setPassword(passwordEncoder.encode(newPassword));
        }
    }

}