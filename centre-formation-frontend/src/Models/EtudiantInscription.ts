export interface EtudiantInscription {
  etudiantId: number;
  matricule: string;
  nom: string;
  prenom: string;
  email?: string;
  dateInscription: Date;
  statut: string;
  moyenne?: number;
  nbNotes?: number;
}