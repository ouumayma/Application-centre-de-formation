import { Cours } from "./Cours";
import { Etudiant } from "./Etudiant";


export interface Inscription {
  id?: number;
  dateInscription?: string;
  statut?: string;
  etudiantId?: number;
  etudiantNom?: string;
  etudiantPrenom?: string;
  etudiantMatricule?: string;
  coursId?: number;
  coursTitre?: string;
  coursCode?: string;
}