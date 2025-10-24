package tn.esprit.gestionzoo.entities;

public class Penguin extends Aquatiques {
    private float swimmingDepth;
    //constructeur :
   public Penguin(){}
    public Penguin(String family,String name,int age ,
                   boolean isMammal,String habitat,float swimmingDepth){
       super(family, name, age, isMammal, habitat);
       this.swimmingDepth=swimmingDepth;
    }
    //getters and setters :
    public void setSwimmingDepth(float s){
        this.swimmingDepth=s;
    }
    public float getSwimmingDepth(){
        return swimmingDepth;
    }
    //redefinition :
    @Override
    public String toString(){
       return super.toString()+" swimming depth "+swimmingDepth;
    }
    @Override
    public void swim (){System.out.println("this penguin is swimming ");}
}
