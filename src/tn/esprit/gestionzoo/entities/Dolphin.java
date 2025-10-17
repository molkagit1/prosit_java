package tn.esprit.gestionzoo.entities;

public class Dolphin extends Aquatiques{
    private float swimmingSpeed;
    //constructeur:
   public Dolphin(){}
    public Dolphin(String family,String name,int age ,boolean isMammal,
                   String habitat,float swimmingSpeed){
       super(family, name, age, isMammal, habitat);
       this.swimmingSpeed=swimmingSpeed;
    }
    //getters and setters :
    public void setSwimmingSpeed(float swimmingSpeed){
        this.swimmingSpeed=swimmingSpeed;
    }
    public float getSwimmingSpeed(){
        return swimmingSpeed;
    }
    //redefintion :
    @Override
    public String toString(){
       return super.toString()+" swimming speed "+swimmingSpeed;
    }
    //fonction swim :
    @Override
    public void swim(){
       System.out.println("This dolphin is swimming.");
    }
}
