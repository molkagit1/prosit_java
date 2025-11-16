package tn.esprit.gestionzoo.entities;

public class Zoo {
    Animal[] animals ;
    private String name;
    private String city ;
  //  int nbrCages ;
  public   final int NBRCAGES=25;
    //le compteur des animaux :
    int animalCount ;
    //instruction 25 :
    public  Aquatiques[] AquaticAnimals=new Aquatiques[10];
    //le constructeur :
    public Zoo(){
        this.name="";
        this.city="";
       // this.nbrCages=0;
    }

    public Zoo(String name ,String city ,int nbrCages){
        animals=new Animal[nbrCages];
        this.name=name;
        this.city=city;
       // this.NBRCAGES=nbrCages;

    }
    //getters :
    public String getName(){
        return name;
    }
    public String getCity(){
        return city ;
    }
    //setters:
    public void setName(String name){
        this.name=name;
    }
    public void setCity(String city ){
        this.city=city ;
    }
    public void  displayZoo(){
        System.out.println("la zoo "+this.name+" se situe a "+this.city+
                "et contient "+this.NBRCAGES+" cages ");
    }
    public Aquatiques[]getAquaticAnimals(){
        return AquaticAnimals;
    }
//la modification :
    @Override
    public String toString(){
        return ("le zoo "+this.name+"se trouve a "+this.city+
                "et contient "+this.NBRCAGES+" cages ");
    }
    //prosit 3:
    public boolean addAnimal(Animal animal ){
        //animal unique :
        if (searchAnimal(animal)!=-1){
            System.out.println("l'animal existe deja ");
            return false ;
        }
        //depasser le nombre maximale :
        /*if (animalCount>NBRCAGES){
            System.out.println("le nombre maximum est depasse ");
            return false ;

        }*/
        //modification
        if (isZoofull()){
            System.out.println("le nombre maximum est depasse ");
            return false ;
        }
        animals[animalCount]=animal;
        animalCount++;
        return true ;
    }
    public void displayAnimals(){
        for (int i=0;i<animalCount;i++){
            System.out.println("le nom de l'animal est "+ animals[i].name +
                    "l'age est "+ animals[i].age+"son type est "+ animals[i].isMammal);
        }
    }
    public int searchAnimal(Animal animal ){

        for (int i=0;i<animalCount;i++){
            if (animals[i].name.equals(animal.name)){
                return i;
            }
        }
        return -1;
    }
    public boolean removeAnimal(Animal animal ){
        int pos =searchAnimal(animal);
        if (pos==-1){
            System.out.println("animal n'existe pas ");
            return false ;
        }
        else {
            for (int i=pos;i<animalCount-1;i++){
                animals[i]=animals[i+1];

            }
            animalCount--;
            return true ;
        }
    }
    public boolean isZoofull(){
        if (animalCount>NBRCAGES){
            return true ;
        }
        else {
            return false ;
        }
    }
    public Zoo compareZoo(Zoo z1,Zoo z2){
        if (z1.animalCount>z2.animalCount){
            return z1;
        }
        else if (z1.animalCount<z2.animalCount){
            return z2;
        }
        else {
            return null;
        }
    }
    //instruction 26:
    public void AddAquaticAnimal(Aquatiques aquatic ){
        for (int i=0;i<AquaticAnimals.length;i++){
            if (AquaticAnimals[i]==null){
                AquaticAnimals[i]=aquatic ;
                return ;
            }
        }
        System.out.println("le tableau est deja rempli");
    }
    //instruction 29:
    public float maxPenguinSwimmingDepth() {
        float maxDepth = 0;

        for (Aquatiques a : getAquaticAnimals()) {
            if (a != null && a instanceof Penguin) {
                Penguin p = (Penguin) a;  // cast de Aquatic vers Penguin
                if (p.getSwimmingDepth() > maxDepth) {
                    maxDepth = p.getSwimmingDepth();
                }
            }
        }

        return maxDepth;
    }

}
