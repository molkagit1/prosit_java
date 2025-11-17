package tn.esprit.gestionemployes.entities;

public class departement {
   private int  id ;
   private String nomDepatement ;
    private int nbrEmploye ;
    //les constructeurs :
    public departement(){}
    public departement(int id, String nomDepatement, int nbrEmploye) {
        this.id=id;
        this.nomDepatement=nomDepatement;
        this.nbrEmploye=nbrEmploye;
    }
    //getters and setters :
    public int getId(){
        return id ;

    }
    public String getNomDepatement(){
        return nomDepatement ;
    }
    public int getNbrEmploye(){
        return nbrEmploye ;
    }
    public void setId(int id ){
        this.id=id ;
    }
    public void setNomDepatement(String nomDepatement){
        this.nomDepatement=nomDepatement;
    }
    public void setNbrEmploye(int nbrEmploye){
        this.nbrEmploye=nbrEmploye;
    }
    //redefintion de equals :
    @Override
    public boolean equals (Object o ){
        if (this==null){
            return false;
        }
        if (!(o instanceof departement)){
            return false ;
        }
        employes e =(departement) o;
        return this.id==e.id && this.nomDepatement.equals(e.getNomDepartement());
    }
    //redefinition de to string :
    @Override
    public String toString(){
        return "departement {"+ "id=" + id + ", nom departement ='" + nomDepatement + ", nbr employe ='" + nbrEmploye  +
                +'}';
    }
}
