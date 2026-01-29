//package com.example.ProjetDs.Controller.Web;
//
//import com.example.ProjetDs.Service.*;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.security.core.Authentication;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.*;
//
//@Controller
//@RequestMapping("/etudiant")
//@RequiredArgsConstructor
//@PreAuthorize("hasRole('ETUDIANT')")
//public class EtudiantWebController {
//
//    private final EtudiantService etudiantService;
//    private final CoursService coursService;
//    private final InscriptionService inscriptionService;
//    private final NoteService noteService;
//    private final PlanningService planningService;
//
//    @GetMapping("/dashboard")
//    public String dashboard(Authentication auth, Model model) {
//        String email = auth.getName();
//        // Récupérer l'étudiant connecté
//        model.addAttribute("message", "Bienvenue " + email);
//        return "etudiant/dashboard";
//    }
//
//    @GetMapping("/mes-cours")
//    public String mesCours(Authentication auth, Model model) {
//        // Logique pour afficher les cours de l'étudiant
//        model.addAttribute("coursDisponibles", coursService.getAllCours());
//        return "etudiant/mes-cours";
//    }
//
//    @GetMapping("/mes-notes")
//    public String mesNotes(Authentication auth, Model model) {
//        // Logique pour afficher les notes
//        return "etudiant/mes-notes";
//    }
//
//    @GetMapping("/emploi-du-temps")
//    public String emploiDuTemps(Authentication auth, Model model) {
//        // Logique pour afficher l'emploi du temps
//        return "etudiant/emploi-du-temps";
//    }
//
//    @PostMapping("/inscription/{coursId}")
//    public String inscrireCours(@PathVariable Long coursId, Authentication auth) {
//        // Logique pour inscrire l'étudiant au cours
//        return "redirect:/etudiant/mes-cours";
//    }
//}
