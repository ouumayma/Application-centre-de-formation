import { Groupe } from "./Groupe";
import { Inscription } from "./Inscription";
import { Note } from "./Note";
import { Specialite } from "./Specialite";

export interface Etudiant {
  id?: number;
  matricule?: string;
  nom: string;
  prenom: string;
  email: string;
  dateInscription?: string;
  dateNaissance?: string;
  telephone?: string;
  adresse?: string;
  groupeId?: number;
  groupeNom?: string;
  specialiteId?: number;
  specialiteNom?: string;
}