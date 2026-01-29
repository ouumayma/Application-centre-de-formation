import { Formateur } from "./Formateur";
import { Groupe } from "./Groupe";
import { Specialite } from "./Specialite";


export interface Cours {
  id?: number;
  code?: string;
  titre: string;
  description?: string;
  nbHeures?: number;
  coefficient?: number;
  formateurId?: number;
  formateurNom?: string;
  sessionId?: number;
  sessionNom?: string;
  nbInscrits?: number;
}
