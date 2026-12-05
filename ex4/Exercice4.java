class Livre {
    private String titre;
    private String auteur;
    private int annee;
    private boolean disponible;

    public Livre() {
        titre = "Sans titre";
        auteur = "Inconnu";
        annee = 2026;
        disponible = true;
    }

    public Livre(String t, String a) {
        this(t, a, 2026);
    }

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

public class Exercice4 {
    public static void main(String[] args) {
        Livre l1 = new Livre("La Boite a merveilles", "Sefrioui", 1954);
        Livre l2 = new Livre("Initiation a la POO", "Berka");
        Livre l3 = new Livre();

        l1.afficher();
        l2.afficher();
        l3.afficher();
    }
}
