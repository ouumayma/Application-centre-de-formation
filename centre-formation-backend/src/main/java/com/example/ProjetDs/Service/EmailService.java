package com.example.ProjetDs.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailService {

    private final JavaMailSender mailSender;

    public void sendWelcomeEmail(String to, String nom) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(to);
            message.setSubject("Bienvenue au Centre de Formation");
            message.setText("Bonjour " + nom + ",\n\n" +
                    "Bienvenue dans notre centre de formation!\n" +
                    "Votre compte a été créé avec succès.\n\n" +
                    "Mot de passe par défaut: password123\n" +
                    "Veuillez le changer lors de votre première connexion.\n\n" +
                    "Cordialement,\nL'équipe de formation");

            mailSender.send(message);
            log.info("Email de bienvenue envoyé à: {}", to);
        } catch (Exception e) {
            log.error("Erreur lors de l'envoi de l'email de bienvenue", e);
        }
    }

    public void sendInscriptionConfirmation(String to, String coursTitre) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(to);
            message.setSubject("Confirmation d'inscription au cours");
            message.setText("Votre inscription au cours '" + coursTitre +
                    "' a été confirmée avec succès.\n\n" +
                    "Vous pouvez consulter votre emploi du temps sur la plateforme.\n\n" +
                    "Cordialement,\nL'équipe de formation");

            mailSender.send(message);
            log.info("Email de confirmation d'inscription envoyé à: {}", to);
        } catch (Exception e) {
            log.error("Erreur lors de l'envoi de l'email de confirmation", e);
        }
    }

    public void notifyFormateurInscription(String to, String etudiantNom, String coursTitre) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(to);
            message.setSubject("Nouvelle inscription à votre cours");
            message.setText("L'étudiant " + etudiantNom +
                    " s'est inscrit à votre cours '" + coursTitre + "'.\n\n" +
                    "Cordialement,\nL'équipe de formation");

            mailSender.send(message);
            log.info("Notification d'inscription envoyée au formateur: {}", to);
        } catch (Exception e) {
            log.error("Erreur lors de l'envoi de la notification au formateur", e);
        }
    }

    public void notifyFormateurDesinscription(String to, String etudiantNom, String coursTitre) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(to);
            message.setSubject("Désinscription d'un étudiant");
            message.setText("L'étudiant " + etudiantNom +
                    " s'est désinscrit de votre cours '" + coursTitre + "'.\n\n" +
                    "Cordialement,\nL'équipe de formation");

            mailSender.send(message);
            log.info("Notification de désinscription envoyée au formateur: {}", to);
        } catch (Exception e) {
            log.error("Erreur lors de l'envoi de la notification au formateur", e);
        }
    }
}
