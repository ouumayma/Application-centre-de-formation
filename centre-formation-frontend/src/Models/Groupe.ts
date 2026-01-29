// src/Models/Groupe.ts
export interface Groupe {
  id?: number;
  code: string;
  nom: string;
  capaciteMax?: number;
  etudiantsNoms?: string[];  // ← nouveau champ !
}