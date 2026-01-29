package com.example.ProjetDs.Config;

import com.example.ProjetDs.Entity.*;
import com.example.ProjetDs.Repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepository;
    private final EtudiantRepository etudiantRepository;
    private final FormateurRepository formateurRepository;
    private final CoursRepository coursRepository;
    private final GroupeRepository groupeRepository;
    private final SpecialiteRepository specialiteRepository;
    private final SessionPedagogiqueRepository sessionRepository;
    private final PasswordEncoder passwordEncoder;
    private final InscriptionRepository inscriptionRepository;
    private final NoteRepository noteRepository;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            initializeData();
        }
    }

    private void initializeData() {
        System.out.println("=== Début chargement des données initiales ===");

        // 1. Spécialités
        Specialite info = createSpecialite("INFO", "Informatique", "Génie informatique et systèmes");
        Specialite reseaux = createSpecialite("RESEAUX", "Réseaux et Télécommunications", "Réseaux informatiques");

        // 2. Groupes
        Groupe groupeTP1 = createGroupe("TP1", "Groupe TP 1", 30);
        Groupe groupeTP2 = createGroupe("TP2", "Groupe TP 2", 28);
        Groupe groupeTD1 = createGroupe("TD1", "Groupe TD 1", 25);

        // 3. Session pédagogique
        SessionPedagogique session = createSession("Semestre 1 2025-2026", TypeSession.SEMESTRE_1,
                LocalDate.of(2025, 9, 1), LocalDate.of(2026, 1, 31), "2025-2026");

        // 4. ADMIN
        createAdmin("admin", "admin123", "admin@iit.tn", "Admin", "System");

        // 5. FORMATEURS
        Formateur f1 = createFormateur("formateur", "formateur123", "mohamed.zayani@iit.tn",
                "Zayani", "Mohamed", "Architectures Logicielles", "Professeur", "+216 98 765 432");
        Formateur f2 = createFormateur("trabelsi", "formateur2026", "ahmed.trabelsi@iit.tn",
                "Trabelsi", "Ahmed", "Intelligence Artificielle", "Maître Assistant", "+216 99 222 333");
        Formateur f3 = createFormateur("benali", "formateur2026", "sarra.benali@iit.tn",
                "Ben Ali", "Sarra", "Développement Web & Mobile", "Assistante", "+216 98 444 555");

        // 6. ÉTUDIANTS
        Etudiant e1 = createEtudiant("etudiant", "etudiant123", "etudiant@iit.tn",
                "Ben Ali", "Ahmed", LocalDate.of(2003, 5, 15), "+216 20 123 456", "Tunis", groupeTP1, info);
        Etudiant e2 = createEtudiant("etudiant2", "etudiant123", "sara.trabelsi@iit.tn",
                "Trabelsi", "Sara", LocalDate.of(2002, 8, 10), "+216 98 654 321", "Ariana", groupeTP1, info);
        Etudiant e3 = createEtudiant("etudiant3", "etudiant123", "ali.mansouri@iit.tn",
                "Mansouri", "Ali", LocalDate.of(2004, 3, 22), "+216 50 987 654", "Sfax", groupeTP2, reseaux);
        Etudiant e4 = createEtudiant("etudiant4", "etudiant123", "nour.chaabane@iit.tn",
                "Chaabane", "Nour", LocalDate.of(2003, 11, 5), "+216 22 456 789", "Sousse", groupeTD1, info);

        // 7. COURS
        Cours cours1 = createCours("Framework Spring Boot", "Développement d'applications avec Spring Boot", 42, 3.0, f1);
        Cours cours2 = createCours("Angular Avancé", "Développement frontend avec Angular", 28, 2.0, f1);
        Cours cours3 = createCours("Machine Learning avec Python", "Fondamentaux du ML, Scikit-learn", 45, 4.0, f2);
        Cours cours4 = createCours("React & Next.js Moderne", "Applications web performantes", 36, 3.0, f3);

        // 8. INSCRIPTIONS (pour que les notes soient valides)
        createInscription(e1, cours1);
        createInscription(e1, cours2);
        createInscription(e2, cours1);
        createInscription(e2, cours2);
        createInscription(e3, cours3);
        createInscription(e4, cours4);

        // 9. NOTES (2 notes par étudiant, sur des cours différents)
        // Étudiant 1 (Ahmed) : notes sur cours 1 et cours 2
        createNote(16.5, TypeEvaluation.EXAMEN, LocalDate.of(2025, 12, 20), "Très bon travail", e1, cours1);
        createNote(14.0, TypeEvaluation.CONTROLE_CONTINU, LocalDate.of(2025, 11, 15), "Bon niveau", e1, cours2);

        // Étudiant 2 (Sara) : notes sur cours 1 et cours 2
        createNote(12.5, TypeEvaluation.EXAMEN, LocalDate.of(2025, 12, 18), "Peut mieux faire", e2, cours1);
        createNote(15.0, TypeEvaluation.PROJET, LocalDate.of(2025, 12, 5), "Bon projet", e2, cours2);

        // Étudiant 3 (Ali) : notes sur cours 3
        createNote(17.0, TypeEvaluation.EXAMEN, LocalDate.of(2025, 12, 22), "Excellent", e3, cours3);
        createNote(13.5, TypeEvaluation.CONTROLE_CONTINU, LocalDate.of(2025, 11, 25), "Correct", e3, cours3);

        // Étudiant 4 (Nour) : notes sur cours 4
        createNote(18.0, TypeEvaluation.PROJET, LocalDate.of(2025, 12, 10), "Très bon projet", e4, cours4);
        createNote(16.0, TypeEvaluation.EXAMEN, LocalDate.of(2025, 12, 15), "Bien", e4, cours4);

        // Message final
        printSummary();
    }

    // Helpers (inchangés, je les garde pour complétude)
    private Specialite createSpecialite(String code, String nom, String description) {
        Specialite s = new Specialite();
        s.setCode(code);
        s.setNom(nom);
        s.setDescription(description);
        return specialiteRepository.save(s);
    }

    private Groupe createGroupe(String code, String nom, int capacite) {
        Groupe g = new Groupe();
        g.setCode(code);
        g.setNom(nom);
        g.setCapaciteMax(capacite);
        return groupeRepository.save(g);
    }

    private SessionPedagogique createSession(String nom, TypeSession type, LocalDate debut, LocalDate fin, String annee) {
        SessionPedagogique s = new SessionPedagogique();
        s.setNom(nom);
        s.setType(type);
        s.setDateDebut(debut);
        s.setDateFin(fin);
        s.setAnneeAcademique(annee);
        return sessionRepository.save(s);
    }

    private void createAdmin(String username, String password, String email, String nom, String prenom) {
        User u = new User();
        u.setUsername(username);
        u.setPassword(passwordEncoder.encode(password));
        u.setEmail(email);
        u.setNom(nom);
        u.setPrenom(prenom);
        u.setRole(User.Role.ADMIN);
        u.setEnabled(true);
        userRepository.save(u);
    }

    private Formateur createFormateur(String username, String password, String email,
                                      String nom, String prenom, String specialite, String grade, String tel) {
        User u = new User();
        u.setUsername(username);
        u.setPassword(passwordEncoder.encode(password));
        u.setEmail(email);
        u.setNom(nom);
        u.setPrenom(prenom);
        u.setRole(User.Role.FORMATEUR);
        u.setEnabled(true);
        userRepository.save(u);

        Formateur f = new Formateur();
        f.setNom(nom);
        f.setPrenom(prenom);
        f.setEmail(email);
        f.setSpecialite(specialite);
        f.setGrade(grade);
        f.setTelephone(tel);
        f.setUser(u);
        return formateurRepository.save(f);
    }

    private Etudiant createEtudiant(String username, String password, String email,
                                    String nom, String prenom, LocalDate naissance, String tel, String adresse,
                                    Groupe groupe, Specialite specialite) {
        User u = new User();
        u.setUsername(username);
        u.setPassword(passwordEncoder.encode(password));
        u.setEmail(email);
        u.setNom(nom);
        u.setPrenom(prenom);
        u.setRole(User.Role.ETUDIANT);
        u.setEnabled(true);
        userRepository.save(u);

        Etudiant e = new Etudiant();
        e.setNom(nom);
        e.setPrenom(prenom);
        e.setEmail(email);
        e.setDateNaissance(naissance);
        e.setTelephone(tel);
        e.setAdresse(adresse);
        e.setGroupe(groupe);
        e.setSpecialite(specialite);
        e.setUser(u);
        return etudiantRepository.save(e);
    }

    private Cours createCours(String titre, String description, int heures, double coeff, Formateur formateur) {
        Cours c = new Cours();
        c.setTitre(titre);
        c.setDescription(description);
        c.setNbHeures(heures);
        c.setCoefficient(coeff);
        c.setFormateur(formateur);
        return coursRepository.save(c);
    }

    private void createInscription(Etudiant etudiant, Cours cours) {
        Inscription i = new Inscription();
        i.setEtudiant(etudiant);
        i.setCours(cours);
        i.setDateInscription(LocalDate.now());
        i.setStatut(StatutInscription.ACTIVE);
        inscriptionRepository.save(i);
    }

    private void createNote(double valeur, TypeEvaluation type, LocalDate date, String commentaire, Etudiant etudiant, Cours cours) {
        Note n = new Note();
        n.setValeur(valeur);
        n.setTypeEvaluation(type);
        n.setDateEvaluation(date);
        n.setCommentaire(commentaire);
        n.setEtudiant(etudiant);
        n.setCours(cours);
        noteRepository.save(n);
        System.out.println("Note créée : " + valeur + " pour " + etudiant.getNom() + " en " + cours.getTitre());
    }

    private void printSummary() {
        System.out.println("=============================================================");
        System.out.println("     DONNÉES INITIALES CHARGÉES AVEC SUCCÈS     ");
        System.out.println("=============================================================");
        System.out.println("Identifiants :");
        System.out.println("  Admin        → admin / admin123");
        System.out.println("  Formateur 1  → formateur / formateur123      (Zayani Mohamed)");
        System.out.println("  Formateur 2  → trabelsi / formateur2026       (Trabelsi Ahmed)");
        System.out.println("  Formateur 3  → benali / formateur2026         (Ben Ali Sarra)");
        System.out.println("  Étudiant 1   → etudiant / etudiant123        (Ben Ali Ahmed)");
        System.out.println("  Étudiant 2   → etudiant2 / etudiant123       (Trabelsi Sara)");
        System.out.println("  Étudiant 3   → etudiant3 / etudiant123       (Mansouri Ali)");
        System.out.println("  Étudiant 4   → etudiant4 / etudiant123       (Chaabane Nour)");
        System.out.println("=============================================================");
        System.out.println("Groupes créés : 3");
        System.out.println("Étudiants créés : 4");
        System.out.println("Cours créés : 4");
        System.out.println("Inscriptions : 6");
        System.out.println("Notes créées : 8 (2 par étudiant)");
        System.out.println("=============================================================");
    }
}