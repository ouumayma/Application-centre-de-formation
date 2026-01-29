import { Cours } from "./Cours";
import { Etudiant } from "./Etudiant";


export interface Note {
  id?: number;
  valeur: number;
  typeEvaluation: string;
  dateEvaluation?: string;
  commentaire?: string;
  etudiantId?: number;
  etudiantNom?: string;
  etudiantPrenom?: string;
  coursId?: number;
  coursTitre?: string;
}