package tn.esprit.gestionzoo.main;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import tn.esprit.gestionzoo.entities.Animal;
import tn.esprit.gestionzoo.entities.Aquatiques;
import tn.esprit.gestionzoo.entities.Dolphin;
import tn.esprit.gestionzoo.entities.Zoo;
import tn.esprit.gestionzoo.entities.Terrestrial;
import tn.esprit.gestionzoo.entities.Penguin;

import java.util.Scanner;
public class ZooManagement {
    public static void main(String[] args) {
int nbrCages=20;
String ZooName="my zoo";
int nombre;
String nomZoo="";
System.out.println("le zoo "+ZooName+" comporte "+nbrCages+" cages ");
//2:
        Scanner scanner = new Scanner(System.in);
       do{
           System.out.println("saisir le nom de zoo ");
            nomZoo=scanner.nextLine();
       }
       while (nomZoo.equals(""));
 do {
     System.out.println("saisir le nombre des animaux ");
      nombre=scanner.nextInt();
 }
 while (nombre <0);
 System.out.println(nomZoo+" comporte "+nombre+" cages ");
 //prosit 2:
        Animal lion=new Animal();
        lion.setName("simba");
        lion.setFamily("carnivores");
        lion.setAge(12);
        lion.setMammal(true);
        Zoo myZoo=new Zoo();
        //myZoo.nbrCages=25;
        myZoo.setCity("new york");
        myZoo.setName("national park ");
        //apres ajout constructeur :
        Animal autreLion=new Animal("ours","winnie",4,true);
        Zoo autreZoo=new Zoo("happy land ","paris",50);
        System.out.println("le zoo"+autreZoo.getName()+"se trouve a"+autreZoo.getCity()
        +"et comporte"+autreZoo.NBRCAGES);
        System.out.println("la methode display :");
        autreZoo.displayZoo();
        System.out.println(myZoo);
        System.out.println(myZoo.toString());
        //pour le premier addAnimal :
        Animal rat= new Animal("rats","rattatouille",2,true);
        autreZoo.addAnimal(rat);
        Animal elephant=new Animal ("elephant","dumbo",15,true);
        autreZoo.addAnimal(elephant);
        autreZoo.displayAnimals();
        //test methode recherche :
        if (autreZoo.searchAnimal(elephant)!=-1){
            System.out.println("l'elephant existe");
        }
        //comparaison zoo :
        Zoo Z=new Zoo();
        Zoo grande =Z.compareZoo(myZoo, autreZoo);
        if (grande != null) {
            System.out.println("le zoo le plus important est " + grande.getName());
        } else {
            System.out.println("Les deux zoos ont le même nombre d'animaux.");
        }

//prosit 5:
        //21/instance de chaque classe avec constructeur par deafut :
        Aquatiques fish1=new Aquatiques();
        Terrestrial tiger1=new Terrestrial();
        Dolphin dol1=new Dolphin();
        Penguin pen1=new Penguin();
        //22/instance de chaque classe avec constructeur par  defaut :
        Aquatiques fish= new Aquatiques("fish","nemo",5,false,"ocean");
        Terrestrial tiger=new Terrestrial("mammals","tigger",10,true,4);
        Dolphin dol=new Dolphin("fishes","dodo",12,true,"ocean",37);
        Penguin pen=new Penguin("penguins","steve",3,false,"antracrtica",15);
        //23/l'affichage :
        System.out.println(fish);
        System.out.println(tiger);
        System.out.println(dol);
        System.out.println(pen);
        //24/method swim :
        fish.swim();
        dol.swim();
        pen.swim();
//prosit 6:
        //instruction 26:
        Aquatiques fish22=new Aquatiques("fish","dorry",1,false,"ocean ");
        Aquatiques fish23=new Aquatiques("fishies ","deloures",2,false,"ocean " );
        //instruction 27:
        fish.swim();
        dol.swim();
        pen.swim();
        Zoo my_zoo=new Zoo();
        my_zoo.AddAquaticAnimal(fish22);
        my_zoo.AddAquaticAnimal(fish23);
        for (Aquatiques a : my_zoo.getAquaticAnimals()){
            if (a!=null ){
                a.swim();
            }
        }



    }
    }
