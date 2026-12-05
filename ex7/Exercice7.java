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

    public Livre(Livre autre) {
        titre = autre.titre;
        auteur = autre.auteur;
        annee = autre.annee;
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

public class Exercice7 {
    public static void main(String[] args) {
        Livre original = new Livre("Clean Code", "Martin", 2008);
        Livre meme = original;
        Livre copie = new Livre(original);

        copie.emprunter();
        System.out.println("Apres copie.emprunter() :");
        System.out.print("  original : "); original.afficher();
        System.out.print("  copie    : "); copie.afficher();

        meme.emprunter();
        System.out.println("Apres meme.emprunter() :");
        System.out.print("  original : "); original.afficher();
    }
}
