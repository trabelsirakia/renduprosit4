package tn.esprit.gestionzoo.entities;

public class Animal {
    private String family;
    private String name;
    private int age;
    private boolean isMammal;
    // Setters
    public void setFamily(String family) {
        this.family = family;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
       if (age>=0){
           this.age=age;
       }else {
           System.out.println("Errue , age est ivalide !");
       }
    }

    public void setIsMammal(boolean isMammal) {
        this.isMammal = isMammal;
    }

    // Getters
    public String getFamily() {
        return family;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public boolean getIsMammal() {
        return isMammal;
    }
    //
    public Animal(String family, String name, int age, boolean isMammal){
        this.family =family;
        this.name=name;
        this.age=age;
        this.isMammal=isMammal;

    }
    // Méthode pour afficher avec displayAnimal()
     public void displayAnimal() {
        System.out.println("Famille : " + family);
        System.out.println("Nom : " + name);
        System.out.println("Âge : " + age);
        System.out.println("Mammifère : " + isMammal);
    }
    //  Redéfinition de toString()
    @Override
    public String toString() {
        return "tn.esprit.gestionzoo.entities.Animal [Famille = " + family + ", Nom = " + name +
                ", Âge = " + age + ", Mammifère = " + isMammal + "]";
    }
}





