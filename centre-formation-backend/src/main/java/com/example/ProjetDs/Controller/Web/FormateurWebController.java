//package com.example.ProjetDs.Controller.Web;
//import com.example.ProjetDs.Service.CoursService;
//import com.example.ProjetDs.Service.InscriptionService;
//import com.example.ProjetDs.Service.NoteService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.security.core.Authentication;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.*;
//
//@Controller
//@RequestMapping("/formateur")
//@RequiredArgsConstructor
//@PreAuthorize("hasRole('FORMATEUR')")
//public class FormateurWebController {
//
//    private final CoursService coursService;
//    private final NoteService noteService;
//    private final InscriptionService inscriptionService;
//
//    @GetMapping("/dashboard")
//    public String dashboard(Authentication auth, Model model) {
//        String email = auth.getName();
//        model.addAttribute("message", "Bienvenue " + email);
//        return "formateur/dashboard";
//    }
//
//    @GetMapping("/mes-cours")
//    public String mesCours(Authentication auth, Model model) {
//        // Récupérer les cours du formateur connecté
//        model.addAttribute("cours", coursService.getAllCours());
//        return "formateur/mes-cours";
//    }
//
//    @GetMapping("/cours/{id}/etudiants")
//    public String etudiantsCours(@PathVariable Long id, Model model) {
//        try {
//            model.addAttribute("cours", coursService.getCoursById(id));
//        } catch (Throwable e) {
//            throw new RuntimeException(e);
//        }
//        model.addAttribute("inscriptions", inscriptionService.getInscriptionsByCours(id));
//        return "formateur/cours-etudiants";
//    }
//
//    @GetMapping("/cours/{id}/notes")
//    public String gestionNotes(@PathVariable Long id, Model model) {
//        try {
//            model.addAttribute("cours", coursService.getCoursById(id));
//        } catch (Throwable e) {
//            throw new RuntimeException(e);
//        }
//        model.addAttribute("notes", noteService.getNotesByCours(id));
//        return "formateur/gestion-notes";
//    }
//}
