package tn.esprit.gestionemploye.fonctions;
import tn.esprit.gestion.employe.interfaces.IDepartment;
import tn.esprit.gestionemployes.entities.departement;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.lang.*;
import java.util.TreeSet;

public class DepartementHashSet implements IDepartment <departement> {
    private Set <departement> dep=new HashSet<>()
    //l'ajout d'un departement :
   @Override
    public void ajouterDepartement (departement d ){
        dep.add(d);

   }
   //la recherche d'un departement :
   @Override
   public boolean rechercherDepartement(String nom){
        for (departement d : dep) {
            if (d.getNomDepatement().equals(nom)) {
                return true ;
            }
        }
        return false ;
   }
   //la recherche d'un departement 2eme version
   public boolean rechercherDepartement(departement d){
         if (dep.contains(d)){
             return true ;
         }
         return false ;
   }
   //la suppression :
   public void supprimerDepartement(departement d){
        dep.remove(d);
   }
    public void displayDepartement(){
        for (departement d : dep) {
            System.out.println(d);
        }
    }
    public TreeSet<departement> trierDepartementById(){
        TreeSet<departement> sortedSet = new TreeSet<>(Comparator.comparingInt(departement  ::getId));
        sortedSet.addAll(dep);

        return sortedSet;

    }

}
