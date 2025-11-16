package tn.esprit.gestionzoo.entities;

public class Terrestrial extends Animal  {
    private int nbrlegs ;
    //constructeur :
   public Terrestrial(){}
    public Terrestrial(String family,String name,int age ,boolean isMammal,int nbrlegs ){
       super (family,name,age,isMammal);
       this.nbrlegs=nbrlegs;
    }
    //getters and setters :
   public  void setNbrlegs(int n){
        this.nbrlegs=n;
    }
    public int getNbrlegs(){
        return nbrlegs;
    }
    //reddefintion :
    @Override
    public String toString(){
       return super.toString()+",nbr legs "+nbrlegs;
    }
}
