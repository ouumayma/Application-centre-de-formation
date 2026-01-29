//package com.example.ProjetDs.Controller.Web;
//
//
//import com.example.ProjetDs.Entity.Cours;
//import com.example.ProjetDs.Entity.Etudiant;
//import com.example.ProjetDs.Service.CoursService;
//import com.example.ProjetDs.Service.EtudiantService;
//import com.example.ProjetDs.Service.FormateurService;
//import com.example.ProjetDs.Service.StatistiqueService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.servlet.mvc.support.RedirectAttributes;
//
//@Controller
//@RequestMapping("/admin")
//@RequiredArgsConstructor
//@PreAuthorize("hasRole('ADMIN')")
//public class AdminController {
//
//    private final EtudiantService etudiantService;
//    private final CoursService coursService;
//    private final FormateurService formateurService;
//    private final StatistiqueService statistiqueService;
//
//    @GetMapping("/dashboard")
//    public String dashboard(Model model) {
//        model.addAttribute("stats", statistiqueService.getDashboardStats());
//        model.addAttribute("coursPopulaires", coursService.getCoursPopulaires());
//        return "admin/dashboard";
//    }
//
//    // Gestion des étudiants
//    @GetMapping("/etudiants")
//    public String listEtudiants(Model model) {
//        model.addAttribute("etudiants", etudiantService.getAllEtudiants());
//        return "admin/etudiants";
//    }
//
//    @GetMapping("/etudiants/nouveau")
//    public String showNewEtudiantForm(Model model) {
//        model.addAttribute("etudiant", new Etudiant());
//        return "admin/etudiant-form";
//    }
//
//    @PostMapping("/etudiants")
//    public String saveEtudiant(@ModelAttribute Etudiant etudiant, RedirectAttributes redirectAttributes) {
//        etudiantService.createEtudiant(etudiant);
//        redirectAttributes.addFlashAttribute("message", "Étudiant créé avec succès!");
//        return "redirect:/admin/etudiants";
//    }
//
//    @GetMapping("/etudiants/edit/{id}")
//    public String showEditEtudiantForm(@PathVariable Long id, Model model) {
//        try {
//            model.addAttribute("etudiant", etudiantService.getEtudiantById(id));
//        } catch (Throwable e) {
//            throw new RuntimeException(e);
//        }
//        return "admin/etudiant-form";
//    }
//
//    @PostMapping("/etudiants/update/{id}")
//    public String updateEtudiant(
//            @PathVariable Long id,
//            @ModelAttribute Etudiant etudiant,
//            RedirectAttributes redirectAttributes) {
//        try {
//            etudiantService.updateEtudiant(id, etudiant);
//        } catch (Throwable e) {
//            throw new RuntimeException(e);
//        }
//        redirectAttributes.addFlashAttribute("message", "Étudiant modifié avec succès!");
//        return "redirect:/admin/etudiants";
//    }
//
//    @GetMapping("/etudiants/delete/{id}")
//    public String deleteEtudiant(@PathVariable Long id, RedirectAttributes redirectAttributes) {
//        try {
//            etudiantService.deleteEtudiant(id);
//        } catch (Throwable e) {
//            throw new RuntimeException(e);
//        }
//        redirectAttributes.addFlashAttribute("message", "Étudiant supprimé avec succès!");
//        return "redirect:/admin/etudiants";
//    }
//
//    // Gestion des cours
//    @GetMapping("/cours")
//    public String listCours(Model model) {
//        model.addAttribute("cours", coursService.getAllCours());
//        return "admin/cours";
//    }
//
//    @GetMapping("/cours/nouveau")
//    public String showNewCoursForm(Model model) {
//        model.addAttribute("cours", new Cours());
//        model.addAttribute("formateurs", formateurService.getAllFormateurs());
//        return "admin/cours-form";
//    }
//
//    @PostMapping("/cours")
//    public String saveCours(@ModelAttribute Cours cours, RedirectAttributes redirectAttributes) {
//        coursService.createCours(cours);
//        redirectAttributes.addFlashAttribute("message", "Cours créé avec succès!");
//        return "redirect:/admin/cours";
//    }
//
//    // Gestion des formateurs
//    @GetMapping("/formateurs")
//    public String listFormateurs(Model model) {
//        model.addAttribute("formateurs", formateurService.getAllFormateurs());
//        return "admin/formateurs";
//    }
//}
