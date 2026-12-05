class Livre {
    private String titre;
    private String auteur;
    private int annee;
    private boolean disponible;

    public Livre(String t, String a, int an) {
        if (t.isEmpty()) {
            throw new IllegalArgumentException("le titre est vide");
        }
        if (an < 1450 || an > 2026) {
            throw new IllegalArgumentException("annee impossible : " + an);
        }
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

public class Exercice5 {
    public static void main(String[] args) {
        Livre l1 = new Livre("La Boite a merveilles", "Sefrioui", 1954);
        l1.afficher();

        try {
            Livre l2 = new Livre("Le Passe simple", "Chraibi", 3054);
            l2.afficher();
        } catch (IllegalArgumentException e) {
            System.out.println("Livre refuse : " + e.getMessage());
        }

        try {
            Livre l3 = new Livre("", "Anonyme", 2020);
            l3.afficher();
        } catch (IllegalArgumentException e) {
            System.out.println("Livre refuse : " + e.getMessage());
        }
    }
}
