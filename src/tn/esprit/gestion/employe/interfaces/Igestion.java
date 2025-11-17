package tn.esprit.gestion.employe.interfaces;

public interface Igestion <T>{
    public void ajouterEmploye(T t);
    public boolean rechercherEmploye(String nom);
    public boolean rechercherEmploye(T t);
    public void supprimerEmploye(T t);
    public void displayEmploye();
    public void trierEmployeParId();
    public void trierEmployeParNomDépartementEtGrade();
}
