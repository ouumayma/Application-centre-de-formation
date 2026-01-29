package com.example.ProjetDs.Service;


import com.example.ProjetDs.Dto.CreateEtudiantRequest;
import com.example.ProjetDs.Dto.EtudiantDTO;
import com.example.ProjetDs.Dto.UpdateEtudiantRequest;
import com.example.ProjetDs.Dto.UpdateProfilEtudiantDTO;
import com.example.ProjetDs.Entity.Etudiant;
import com.example.ProjetDs.Entity.Groupe;
import com.example.ProjetDs.Entity.Specialite;
import com.example.ProjetDs.Entity.User;
import com.example.ProjetDs.Repository.EtudiantRepository;
import com.example.ProjetDs.Repository.GroupeRepository;
import com.example.ProjetDs.Repository.SpecialiteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class EtudiantService {

    private final EtudiantRepository etudiantRepository;
    private final GroupeRepository groupeRepository;
    private final SpecialiteRepository specialiteRepository;
    private final AuthService authService;

    public List<EtudiantDTO> getAllEtudiants() {
        return etudiantRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public EtudiantDTO getEtudiantById(Long id) {
        Etudiant etudiant = etudiantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Etudiant not found"));
        return convertToDTO(etudiant);
    }
    public EtudiantDTO getEtudiantByUserId(Long userId) {
        Etudiant etudiant = etudiantRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Étudiant non trouvé pour l'utilisateur ID: " + userId));
        return convertToDTO(etudiant);
    }


    @Transactional
    public EtudiantDTO createEtudiant(CreateEtudiantRequest request) {
        Etudiant etudiant = new Etudiant();
        etudiant.setNom(request.getNom());
        etudiant.setPrenom(request.getPrenom());
        etudiant.setEmail(request.getEmail());
        etudiant.setDateNaissance(request.getDateNaissance());
        etudiant.setTelephone(request.getTelephone());
        etudiant.setAdresse(request.getAdresse());

        if (request.getGroupeId() != null) {
            Groupe groupe = groupeRepository.findById(request.getGroupeId())
                    .orElseThrow(() -> new RuntimeException("Groupe not found"));
            etudiant.setGroupe(groupe);
        }

        if (request.getSpecialiteId() != null) {
            Specialite specialite = specialiteRepository.findById(request.getSpecialiteId())
                    .orElseThrow(() -> new RuntimeException("Specialite not found"));
            etudiant.setSpecialite(specialite);
        }

        etudiant = etudiantRepository.save(etudiant);
        return convertToDTO(etudiant);
    }

    @Transactional
    public EtudiantDTO updateEtudiant(Long id, UpdateEtudiantRequest request) {
        Etudiant etudiant = etudiantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Etudiant not found"));

        if (request.getNom() != null) etudiant.setNom(request.getNom());
        if (request.getPrenom() != null) etudiant.setPrenom(request.getPrenom());
        if (request.getEmail() != null) etudiant.setEmail(request.getEmail());
        if (request.getDateNaissance() != null) etudiant.setDateNaissance(request.getDateNaissance());
        if (request.getTelephone() != null) etudiant.setTelephone(request.getTelephone());
        if (request.getAdresse() != null) etudiant.setAdresse(request.getAdresse());

        if (request.getGroupeId() != null) {
            Groupe groupe = groupeRepository.findById(request.getGroupeId())
                    .orElseThrow(() -> new RuntimeException("Groupe not found"));
            etudiant.setGroupe(groupe);
        }

        if (request.getSpecialiteId() != null) {
            Specialite specialite = specialiteRepository.findById(request.getSpecialiteId())
                    .orElseThrow(() -> new RuntimeException("Specialite not found"));
            etudiant.setSpecialite(specialite);
        }

        etudiant = etudiantRepository.save(etudiant);
        return convertToDTO(etudiant);
    }

    @Transactional
    public void deleteEtudiant(Long id) {
        if (!etudiantRepository.existsById(id)) {
            throw new RuntimeException("Etudiant not found");
        }
        etudiantRepository.deleteById(id);
    }

    public List<EtudiantDTO> searchEtudiants(String keyword) {
        return etudiantRepository.searchEtudiants(keyword).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private EtudiantDTO convertToDTO(Etudiant etudiant) {
        EtudiantDTO dto = new EtudiantDTO();
        dto.setId(etudiant.getId());
        dto.setMatricule(etudiant.getMatricule());
        dto.setNom(etudiant.getNom());
        dto.setPrenom(etudiant.getPrenom());
        dto.setEmail(etudiant.getEmail());
        dto.setDateInscription(etudiant.getDateInscription());
        dto.setDateNaissance(etudiant.getDateNaissance());
        dto.setTelephone(etudiant.getTelephone());
        dto.setAdresse(etudiant.getAdresse());

        if (etudiant.getGroupe() != null) {
            dto.setGroupeId(etudiant.getGroupe().getId());
            dto.setGroupeNom(etudiant.getGroupe().getNom());
        }

        if (etudiant.getSpecialite() != null) {
            dto.setSpecialiteId(etudiant.getSpecialite().getId());
            dto.setSpecialiteNom(etudiant.getSpecialite().getNom());
        }

        return dto;
    }
    @Transactional
    public void updateProfil(Long userId, UpdateProfilEtudiantDTO dto) {

        Etudiant etudiant = etudiantRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Etudiant non trouvé"));

        User user = etudiant.getUser();

        if (dto.getNom() != null) {
            etudiant.setNom(dto.getNom());
        }
        if (dto.getPrenom() != null) {
            etudiant.setPrenom(dto.getPrenom());
        }
        if (dto.getTelephone() != null) {
            etudiant.setTelephone(dto.getTelephone());
        }
        if (dto.getAdresse() != null) {
            etudiant.setAdresse(dto.getAdresse());
        }



        authService.updatePassword(user, dto.getAncienMotDePasse(), dto.getNouveauMotDePasse());
    }



}























//
//import com.example.ProjetDs.Entity.Etudiant;
//import com.example.ProjetDs.Entity.User;
//import com.example.ProjetDs.Repository.EtudiantRepository;
//import com.example.ProjetDs.Repository.UserRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.List;
//
//@Service
//@RequiredArgsConstructor
//@Transactional
//public class EtudiantService {
//
//    private final EtudiantRepository etudiantRepository;
//    private final UserRepository userRepository;
//    private final PasswordEncoder passwordEncoder;
//    private final EmailService emailService;
//
//    public List<Etudiant> getAllEtudiants() {
//        return etudiantRepository.findAll();
//    }
//
//    public Etudiant getEtudiantById(Long id) throws Throwable {
//        return (Etudiant) etudiantRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Étudiant non trouvé avec l'id: " + id));
//    }
//
//    public Etudiant getEtudiantByMatricule(String matricule) throws Throwable {
//        return (Etudiant) etudiantRepository.findByMatricule(matricule)
//                .orElseThrow(() -> new RuntimeException("Étudiant non trouvé avec le matricule: " + matricule));
//    }
//
//    public Etudiant createEtudiant(Etudiant etudiant) {
//        // Créer un compte utilisateur pour l'étudiant
//        User user = User.builder()
//                .username(etudiant.getEmail())
//                .email(etudiant.getEmail())
//                .password(passwordEncoder.encode("password123")) // Mot de passe par défaut
//                .role(User.Role.ETUDIANT)
//                .enabled(true)
//                .build();
//
//        user = userRepository.save(user);
//        etudiant.setUser(user);
//
//        Etudiant savedEtudiant = (Etudiant) etudiantRepository.save(etudiant);
//
//        // Envoyer email de bienvenue
//        emailService.sendWelcomeEmail(savedEtudiant.getEmail(), savedEtudiant.getNom());
//
//        return savedEtudiant;
//    }
//
//    public Etudiant updateEtudiant(Long id, Etudiant etudiantDetails) throws Throwable {
//        Etudiant etudiant = getEtudiantById(id);
//
//        etudiant.setNom(etudiantDetails.getNom());
//        etudiant.setPrenom(etudiantDetails.getPrenom());
//        etudiant.setEmail(etudiantDetails.getEmail());
//        etudiant.setGroupe(etudiantDetails.getGroupe());
//        etudiant.setSpecialite(etudiantDetails.getSpecialite());
//
//        return (Etudiant) etudiantRepository.save(etudiant);
//    }
//
//    public void deleteEtudiant(Long id) throws Throwable {
//        Etudiant etudiant = getEtudiantById(id);
//        etudiantRepository.delete(etudiant);
//    }
//
//    public List<Etudiant> searchEtudiants(String keyword) {
//        return etudiantRepository.searchEtudiants(keyword);
//    }
//
//    public List<Etudiant> getEtudiantsByGroupe(Long groupeId) {
//        return etudiantRepository.findByGroupeId(groupeId);
//    }
//
//    public List<Etudiant> getEtudiantsBySpecialite(Long specialiteId) {
//        return etudiantRepository.findBySpecialiteId(specialiteId);
//    }}
