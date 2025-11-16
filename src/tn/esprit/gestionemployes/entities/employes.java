package tn.esprit.gestionemployes.entities;

public class employes {
    private int id;
    private String nom;
    private String prenom;
    private String nomDepartement;
    private int grade;
    //construccteur non parametre :
    public employes(){}
    public employes(int id, String nom, String prenom, String nomDepartement, int grade) {
        this.id=id;
        this.nom=nom;
        this.prenom=prenom;
        this.nomDepartement=nomDepartement;
        this.grade=grade;
    }
    //les getters and setters :
    public int setId(int id ){
        this.id = id;
    }
    public void setNom(String nom){
        this.nom = nom;
    }
    public void setPrenom(String prenom){
        this.prenom=prenom;
    }
    public void setNomDepartement(String nomDepartement){
        this.nomDepartement = nomDepartement;
    }
    public void setGrade(int grade){
        this.grade=grade;
    }
    public int getId(){
        return id ;
    }
    public String getNom(){
        return nom;
    }
    public String getPrenom(){
        return prenom;
    }
    public String getNomDepartement(){
        return nomDepartement;
    }
    public int getGrade(){
        return grade;
    }
    //redefintion de equals :
    @Override
    public boolean equals (Object o ){
        if (this==null){
            return false;
        }
        if (!(o instanceof employes)){
            return false ;
        }
        employes e =(employes) o;
        return this.id==e.id && this.nom.equals(e.nom);
    }
    //redefinition de to string :
    @Override
    public String toString(){
        return "employes{"+ "id=" + id + ", nom='" + nom + ", prenom='" + prenom  +
                ", departement='" + nomDepartement  + ", grade=" + grade +
                '}';
    }
}
