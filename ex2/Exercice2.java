class Livre {
    private String titre;
    private String auteur;
    private int annee;
    private boolean disponible;

    public Livre(String t, String a, int an) {
        titre = t;
        auteur = a;
        annee = an;
        disponible = true;
    }

    public void emprunter() {
        disponible = false;
    }

    public void rendre() {
        disponible = true;
    }

    public void afficher() {
        String etat;
        if (disponible) {
            etat = "disponible";
        } else {
            etat = "emprunte";
        }
        System.out.println(titre + " - " + auteur + " (" + annee + ") : " + etat);
    }
}

public class Exercice2 {
    public static void main(String[] args) {
        Livre l1 = new Livre("La Boite a merveilles", "Sefrioui", 1954);
        Livre l2 = new Livre("Le Passe simple", "Chraibi", 1954);
        Livre l3 = new Livre("Clean Code", "Martin", 2008);

        l2.emprunter();

        l1.afficher();
        l2.afficher();
        l3.afficher();
    }
}
