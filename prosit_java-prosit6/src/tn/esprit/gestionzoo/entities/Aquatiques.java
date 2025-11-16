package tn.esprit.gestionzoo.entities;

import tn.esprit.gestionzoo.interfaces.Carnivore;
import tn.esprit.gestionzoo.interfaces.Food;

//prosit 5+instruction 28:
public abstract  class Aquatiques extends Animal implements Carnivore<T> {
    public String habitat;
    //constructeur :
    public Aquatiques(){}
    public Aquatiques(String family,String name ,int age ,boolean isMammal,String habitat){
        super(family,name,age,isMammal);
        this.habitat=habitat;
    }
    //getters and setters :
    public void setHabitat(String habitat ){
        this.habitat=habitat;
    }
    public String getHabitat(){
        return habitat ;
    }
    //redefinition:
    @Override
    public String toString(){
        return super.toString()+" habitat "+habitat;
    }
    //fonction swim :
   /* public void swim(){
        System.out.println("This aquatic animal is swimming.");
    }*/
    //instruction 28:
    public static void swim();
    //prosit 8:
    //instruction 37:
    @override
    public void eatMeat(Food  meat){
        if (meat==Food.MEAT || meat==Food.BOTH){
            System.out.println(getName()+"eats"+meat);
        }
    }
}
