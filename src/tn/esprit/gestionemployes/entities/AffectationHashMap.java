package tn.esprit.gestionemployes.entities;
package tn.esprit.gestionemployes.fonctions;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

//prosit 11
public class AffectationHashMap {
    //instruction 1:
    private HashMap<employes,departement> empdep=new HashMap<>();
    //instruction 2:
    @Override
    public  void ajouterEmployeDepartement(employes e ,departement d){
        empdep.put(e,d);
    }
    //instruction 3:
    @Override
    public void afficherEmployesEtDepartements(){
        if (empdep.isEmpty()){
            System.out.println("aucun employe affecté");
        }
        for (Map.Entry<employes,departement> entry : empdep.entrySet()){
            employes e=entry.getKey();
            departement d=entry.getValue();
            System.out.println("employe"+e.getNom()+"departement"+e.getNomDepartement());
        }
    }
    //instruction 4:
    @Override
    public void supprimerEmploye (employes e){
        empdep.remove(e);
    }
    //instruction 5:
    @Override
    public void supprimerEmployesEtDepartements(employes e, departement d){
        if (empdep.containsKey(e) && empdep.get(e)==d){
            empdep.remove(e);
        }
    }
    //instruction 6:
    @Override
    public void afficherEmployes(){
        for (employes e:empdep.keySet()){
            System.out.println("le nom est "+e.getNom()+"prenom"+e.getPrenom());
        }
    }
    //instruction 7:
    @Override
    public void afficherDepartements(){
     for (departement d :empdep.values()){
         System.out.println(d);
     }
    }
    //instruction 8:
    @Override
    public boolean rechercherEmploye (employes e){
        if (empdep.containsKey(e)) {
            return true ;
        }
        return false ;
    }
    //instruction 9:
    @Override
    public boolean rechercherDepartement (departement d){
        if (empdep.containsValue(d)) {
            return true;
        }
        return false ;
    }
    //instruction 10:
    @Override
    TreeMap<employes, departement> trierMap(){
        return new TreeMap<>(empdep);
    }
}
