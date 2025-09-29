package tn.esprit.gestionzoo.entities;

/*public class Zoo {
    // Constante pour le nombre maximal de cages
    public static final int MAX_CAGES = 25;

    // Tableau pour stocker les animaux
    private Animal[] animals = new Animal[MAX_CAGES];
    private String name;
    private String city;
    private int animalCount = 0; // compteur d'animaux ajoutés

    // Constructeur
    public Zoo(String name, String city) {
        this.name = name;
        this.city = city;
        // animals est déjà initialisé à MAX_CAGES
    }

    // Setters
    public void setName(String name) {
        if (name!=null &&  !name.isEmpty()) {
            this.name = name;
        }
        else {
            System.out.println("Errure, name est invalide !");
        }
    }

    public void setCity(String city) {
        this.city = city;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public int getAnimalCount() {
        return animalCount;
    }

    public Animal[] getAnimals() {
        return animals;
    }

    public int getNbrCages() {
        return MAX_CAGES; // Retourne la constante
    }

    // Afficher les informations du zoo
    public void displayZoo() {
        System.out.println("==== Infos du tn.esprit.gestionzoo.entities.tn.esprit.gestionzoo.entities.Zoo.Zoo ====");
        System.out.println("Nom : " + name);
        System.out.println("Ville : " + city);
        System.out.println("Nombre de cages : " + MAX_CAGES);
    }

    @Override
    public String toString() {
        return "tn.esprit.gestionzoo.entities.tn.esprit.gestionzoo.entities.Zoo.Zoo [Nom = " + name + ", Ville = " + city + ", NbCages = " + MAX_CAGES + "]";
    }
    //
 public  boolean isZooFull(){
        return animalCount>=MAX_CAGES;//return true si le zoo est plein sinon false
 }
    // Ajouter un animal
    public boolean addAnimal(Animal a) {
        // Vérifier la capacité maximale
        if (isZooFull()) {
            System.out.println("Impossible d'ajouter " + a.getName() + " : zoo plein !");
            return false;
        }

        // Vérifier l'unicité (nom unique)
        for (int i = 0; i < animalCount; i++) {
            if (animals[i].getName().equalsIgnoreCase(a.getName())) {
                System.out.println("Impossible d'ajouter " + a.getName() + " : animal déjà présent !");
                return false;
            }
        }

        // Ajouter l'animal
        animals[animalCount] = a;
        animalCount++;
        return true;
    }

    // Afficher tous les animaux
    public void afficherAnimaux() {
        if (animalCount == 0) {
            System.out.println("Aucun animal dans le zoo.");
            return;
        }

        System.out.println("Liste des animaux dans le zoo :");
        for (int i = 0; i < animalCount; i++) {
            System.out.println("- " + animals[i].getName()
                    + " (" + animals[i].getFamily() + "), Age: " + animals[i].getAge()
                    + ", Mammifère: " + animals[i].getIsMammal());
        }
    }

    // Rechercher un animal par nom
    public int rechercherAnimal(String name) {
        for (int i = 0; i < animalCount; i++) {
            if (animals[i].getName().equalsIgnoreCase(name)) {
                return i;
            }
        }
        return -1;
    }

    // Supprimer un animal par nom
    public boolean supprimerAnimal(String name) {
        int index = rechercherAnimal(name);
        if (index == -1) {
            System.out.println("Impossible de supprimer " + name + " : animal non trouvé !");
            return false;
        }

        // Décaler les animaux suivants
        for (int i = index; i < animalCount - 1; i++) {
            animals[i] = animals[i + 1];
        }

        // Supprimer la dernière référence
        animals[animalCount - 1] = null;
        animalCount--;
        System.out.println(name + " a été supprimé du zoo.");
        return true;
    }
    // Vérifie si le zoo est plein
    public boolean isFull() {
        return animalCount >= MAX_CAGES;
    }
    // Compare deux zoos et retourne celui avec le plus d'animaux
    public Zoo compareZoo(Zoo other) {
        if (other == null) return this; // si l'autre zoo est null
        return (this.animalCount >= other.animalCount) ? this : other;
    }
*/
    public class Zoo {
        // Constante pour le nombre maximal de cages
        public static final int MAX_CAGES = 25;

        // Tableau pour stocker les animaux
        private Animal[] animals = new Animal[MAX_CAGES];
        private String name;
        private String city;
        private int animalCount = 0; // compteur d'animaux ajoutés

        // Constructeur
        public Zoo(String name, String city) {
            this.name = name;
            this.city = city;
            // animals est déjà initialisé à MAX_CAGES
        }

        // Setters
        public void setName(String name) {
            //name.isEmpty() est une méthode de string qui retourne true si la chaine est vde ("") , !signifie NON ->on ibverse le résultat
            //isEmpty() est une méthode par défaut de la classe String en Java.
            //
            if(name !=null && !name.isEmpty()){

            this.name = name;}
            else {
                this.name="tn.esprit.gestionzoo.entities.Zoo.Zoo est vide !";
            }

        }

        public void setCity(String city) {
            this.city = city;
        }

        // Getters
        public String getName() {
            return name;
        }

        public String getCity() {
            return city;
        }

        public int getAnimalCount() {
            return animalCount;
        }

        public Animal[] getAnimals() {
            return animals;
        }

        public int getNbrCages() {
            return MAX_CAGES; // Retourne la constante
        }

        // Afficher les informations du zoo
        public void displayZoo() {
            System.out.println("==== Infos du tn.esprit.gestionzoo.entities.Zoo.Zoo ====");
            System.out.println("Nom : " + name);
            System.out.println("Ville : " + city);
            System.out.println("Nombre de cages : " + MAX_CAGES);
        }

        @Override
        public String toString() {
            return "tn.esprit.gestionzoo.entities.Zoo.Zoo [Nom = " + name + ", Ville = " + city + ", NbCages = " + MAX_CAGES + "]";
        }

        // Vérifie si le zoo est plein
        public boolean isZooFull() {
            return animalCount >= MAX_CAGES;//return true ou false
        }


        // Ajouter un animal
        public boolean addAnimal(Animal a) {
            // Vérifier la capacité maximale
            //si la fonction retourne true ..le message s'affiche
            if (isZooFull()) {
                System.out.println("Impossible d'ajouter " + a.getName() + " : zoo plein !");
                return false;
            }

            // Vérifier l'unicité (nom unique)
            for (int i = 0; i < animalCount; i++) {
                if (animals[i].getName().equalsIgnoreCase(a.getName())) {
                    System.out.println("Impossible d'ajouter " + a.getName() + " : animal déjà présent !");
                    return false;
                }
            }

            // Ajouter l'animal
            animals[animalCount] = a;
            animalCount++;
            return true;
        }

        // Afficher tous les animaux
        public void afficherAnimaux() {
            if (animalCount == 0) {
                System.out.println("Aucun animal dans le zoo.");
                return;
            }

            System.out.println("Liste des animaux dans le zoo :");
            for (int i = 0; i < animalCount; i++) {
                System.out.println("- " + animals[i].getName()
                        + " (" + animals[i].getFamily() + "), Age: " + animals[i].getAge()
                        + ", Mammifère: " + animals[i].getIsMammal());
            }
        }

        // Rechercher un animal par nom
        public int rechercherAnimal(String name) {
            for (int i = 0; i < animalCount; i++) {
                if (animals[i].getName().equalsIgnoreCase(name)) {
                    return i;
                }
            }
            return -1;
        }

        // Supprimer un animal par nom
        public boolean supprimerAnimal(String name) {
            int index = rechercherAnimal(name);
            if (index == -1) {
                System.out.println("Impossible de supprimer " + name + " : animal non trouvé !");
                return false;
            }

            // Décaler les animaux suivants
            for (int i = index; i < animalCount - 1; i++) {
                animals[i] = animals[i + 1];
            }

            // Supprimer la dernière référence
            animals[animalCount - 1] = null;
            animalCount--;
            System.out.println(name + " a été supprimé du zoo.");
            return true;
        }
        // Vérifie si le zoo est plein
        public boolean isFull() {
            return animalCount >= MAX_CAGES;
        }
        // Compare deux zoos et retourne celui avec le plus d'animaux
        public Zoo compareZoo(Zoo other) {
            if (other == null) return this; // si l'autre zoo est null
            return (this.animalCount >= other.animalCount) ? this : other;
        }

    }

