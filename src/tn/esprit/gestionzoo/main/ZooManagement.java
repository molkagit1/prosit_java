package tn.esprit.gestionzoo.main;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import tn.esprit.gestionzoo.entities.Animal;
import tn.esprit.gestionzoo.entities.Zoo;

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
        myZoo.city="new york";
        myZoo.name="national park ";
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



    }
    }
