package tn.esprit.gestionzoo.entities;

public class Animal {
  protected   String family ;
    protected String name;
    protected int age ;
    protected boolean isMammal ;
    //instruction 25:
    protected Aquatiques AquaticAnimals []=new Aquatiques[10];

    //les constructeurs :
    public Animal(){
        this.family="";
        this.name="";
        this.age=0;
        this.isMammal=false;
    }
    public Animal(String family,String name,int age ,boolean isMammal){
        this.family=family;
        this.name=name;
        this.age=age;
        this.isMammal=isMammal;
    }
    //getters :
    public String getFamily(){
        return family;
    }
    public String getName (){
        return name;
    }
    public int getAge(){
        return age ;
    }
    public boolean isMammal(){
        return isMammal;
    }
    //setters:
    public void setFamily(String family){
        this.family=family ;
    }
    public void setName(String name){
        this.name=name;
    }
    public void setAge(int age){
        this.age=age ;
    }
    public void setMammal(boolean isMammal) {
        this.isMammal = isMammal;
    }




}
