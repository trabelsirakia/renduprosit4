package tn.esprit.gestionzoo.main;

import java.util.Scanner; // permet de lire les données saisies par l'utilisateur

public class ZooManagement {
   //declaration des variables avec des valeurs par défaut

    private int nbrCages = 20;
    private String zooName = "my zoo";

    void afficherInfos() {
        //Affiche un message pour demander une saisie.
        System.out.print(zooName + " comporte " + nbrCages + " cages ");
    }
  public void lireInfos(){
        Scanner sc = new Scanner(System.in);//creation d'un objet Scanner pour lire des données

      //Lit un entier saisi par l’utilisateur et le stocke dans nbrCages.
      //nbrCages = sc.nextInt();
     // sc.nextLine();//cette ligne vide le retour à la ligne restant
     // System.out.print("Entrer le nom de zoo");
      //sc.nextLine(); → Vide le tampon pour éviter que nextLine() suivant soit sauté.
      //Lit la ligne complète saisie par l’utilisateur et la stocke dans zooName.
      //zooName = sc.nextLine();
      do {
          System.out.print("Entrer le nom du zoo : ");
          zooName = sc.nextLine(); // lire la ligne complète
          if (zooName.isEmpty()) {
              System.out.println("Erreur : le nom du zoo ne peut pas être vide !");
          }
      } while (zooName.isEmpty());

      while (true) {
          System.out.print("Entrer le nombre de cages (entier positif) : ");
          if (sc.hasNextInt()) {           // vérifier que c'est un entier
              nbrCages = sc.nextInt();
              sc.nextLine();               // vider le retour à la ligne
              if (nbrCages > 0) break;    // si positif, sortir de la boucle
              else System.out.println("Erreur : le nombre de cages doit être positif !");
          } else {
              System.out.println("Erreur : veuillez entrer un entier !");
              sc.nextLine();               // vider l'entrée incorrecte
          }
      }


  }




}
