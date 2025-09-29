package tn.esprit.gestionzoo.main;
import tn.esprit.gestionzoo.entities.Zoo;
import tn.esprit.gestionzoo.entities.Animal;

public class Main {
    public static void main(String[] args) {
        // ===== Gestion utilisateur =====
        ZooManagement monZoo = new ZooManagement();
        monZoo.lireInfos();       // Demander à l'utilisateur de saisir les infos
        monZoo.afficherInfos();   // Afficher les infos saisies

        // ===== Création du tn.esprit.gestionzoo.entities.Zoo.Zoo =====
        //tn.esprit.gestionzoo.entities.Zoo.Zoo myZoo = new tn.esprit.gestionzoo.entities.Zoo.Zoo("My tn.esprit.gestionzoo.entities.Zoo.Zoo", "Tunis", 25);
        //myZoo.animals = new Animal[25]; // Initialiser le tableau avec 25 animaux max
//instruction14
        Zoo myZoo = new Zoo("My tn.esprit.gestionzoo.entities.Zoo.Zoo", "Tunis"); // utilise la constante MAX_CAGES


        // ===== Ajouter Lion et Tiger spécifiques en premier =====
        Animal lion = new Animal("Felidae", "Lion", 5, true);
        Animal tiger = new Animal("Tiger", "Shere Khan", 4, true);

        boolean addedLion = myZoo.addAnimal(lion);
        boolean addedTiger = myZoo.addAnimal(tiger);

        System.out.println("\nLion ajouté ? " + addedLion);
        System.out.println("Tiger ajouté ? " + addedTiger);

        // ===== Ajouter d'autres animaux pour tester la capacité =====
        System.out.println("\n--- Ajout d'animaux pour tester la capacité ---");
        for (int i = 1; i <= 23; i++) { // 25 cages - 2 déjà utilisées
            Animal a = new Animal("Famille" + i, "Animal" + i, i, true);
            boolean added = myZoo.addAnimal(a);
            System.out.println(a.getName() + " ajouté ? " + added);
        }

        // ===== Affichage du zoo et des animaux =====
        System.out.println("\n--- Liste des animaux dans le zoo ---");
        myZoo.afficherAnimaux();
        System.out.println("\nNombre d'animaux dans le zoo : " + myZoo.getAnimalCount());

        System.out.println("\n--- Informations générales du zoo ---");
        myZoo.displayZoo();
        System.out.println(myZoo);  // utilise toString() si redéfini
        System.out.println(myZoo.toString());

        // ===== Test de recherche d'un animal =====
        System.out.println("\n--- Test de recherche ---");

        // 1️⃣ Recherche du premier Lion
        int indiceLion = myZoo.rechercherAnimal("Lion");
        System.out.println("\nRecherche de 'Lion' :");
        if (indiceLion != -1) {
            System.out.println("Lion trouvé à l'indice : " + indiceLion);
            myZoo.getAnimals()[indiceLion].displayAnimal();
        } else {
            System.out.println("Lion non trouvé");
        }

        // 2️⃣ Création d'un second Lion identique
        Animal lion2 = new Animal("Felidae", "Lion", 5, true);
        int indiceLion2 = myZoo.rechercherAnimal(lion2.getName());
        System.out.println("\nRecherche du second 'Lion' (avant ajout) : " + indiceLion2);

        // Ajouter le second Lion et rechercher à nouveau
        boolean addedLion2 = myZoo.addAnimal(lion2);
        System.out.println("Second Lion ajouté ? " + addedLion2);

        int indiceLion2Ajout = myZoo.rechercherAnimal(lion2.getName());
        System.out.println("Recherche du second 'Lion' (après ajout) : " + indiceLion2Ajout);

        // ===== Informations finales =====
        System.out.println("\nAnimal créé : " + lion.getName() + " (" + lion.getFamily() + ")");
        System.out.println("tn.esprit.gestionzoo.entities.Zoo.Zoo créé : " + myZoo.getName()
                + " situé à " + myZoo.getCity()
                //+ " avec " + myZoo.getNbrCages() + " cages");
                //instruc14
                + " avec " + Zoo.MAX_CAGES + " cages");


// ===== Test de suppression d'un animal =====
        System.out.println("\n--- Test de suppression ---");

// Supprimer l’animal "Lion"
        boolean supprimeLion = myZoo.supprimerAnimal("Lion");
        System.out.println("Suppression de 'Lion' réussie ? " + supprimeLion);

// Afficher la liste des animaux après suppression
        System.out.println("\n--- Liste des animaux après suppression ---");
        myZoo.afficherAnimaux();
        System.out.println("\nNombre d'animaux dans le zoo après suppression : " + myZoo.getAnimalCount());


        Zoo zoo1 = new Zoo("Zoo1", "Tunis");
        Zoo zoo2 = new Zoo("Zoo2", "Sfax");

// Ajouter quelques animaux
        zoo1.addAnimal(new Animal("Felidae", "Lion", 5, true));
        zoo1.addAnimal(new Animal("Canidae", "Wolf", 3, true));

        zoo2.addAnimal(new Animal("Aves", "Parrot", 2, false));

// Vérifier si un zoo est plein
        System.out.println("Zoo1 plein ? " + zoo1.isFull());
        System.out.println("Zoo2 plein ? " + zoo2.isFull());

// Comparer deux zoos
        Zoo zooPlusGrand = zoo1.compareZoo(zoo2);
        System.out.println("Le zoo avec le plus d'animaux est : " + zooPlusGrand.getName());


    }

}
