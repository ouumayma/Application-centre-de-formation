import { Cours } from "./Cours";
import { Specialite } from "./Specialite";


export interface Formateur {
  id?: number;
  nom: string;
  prenom: string;
  specialite: string;
  email: string;
  telephone?: string;
  grade?: string;
}