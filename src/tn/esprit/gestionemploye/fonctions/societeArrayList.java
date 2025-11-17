package tn.esprit.gestionemploye.fonctions;


import tn.esprit.gestion.employe.interfaces.Igestion;
import tn.esprit.gestionemployes.entities.employes;

import java.util.ArrayList;

public class societeArrayList implements Igestion<employes> {
    private list <employes> listEmp=new ArrayList<>();
    //l'ajout d'un employe :
    @Override
    public void  ajouterEmploye(employes e){
        listEmp.add(e);
    }
    //recherche d'un employe :
    @Override
    public boolean rechercherEmploye(String nom ){
        for (employes e:listEmp){
            if (e.getNom().equals(nom)){
                return true;
            }
        }
        return false ;
    }
    //recherche employe 2:
    @Override :
    public boolean rechercherEmploye(employes e){
        return listEmp.contains(e);
    }
    //suppression d'un employes :


    @Override
    public void supprimerEmploye(employes e) {
        listEmp.remove(e);
    }
    //l'affichage des employes :
    @Override
    public void displayEmploye (){
        for (employes e:listEmp){
            System.out.println(e);
        }
    }
    //le tri par id :
    @Override
    public void trierEmployeParId() {
        collections.sort(listEmp);
    }
    //le tri par departement et grade :
    @Override
    public void trierEmployeParNomDépartementEtGrade(){
        listEmp.sort(employeComparator);

    }
    comparator <employe> employeComparator=comparator.comparing
            (employe.getNomDepatement(), String.CASE_INSENSITIVE_ORDER).
            thenComparingInt(employe.getGrade).
            thenComparing(Employe::getNom, String.CASE_INSENSITIVE_ORDER);

}
