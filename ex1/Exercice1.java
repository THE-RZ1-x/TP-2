class Livre {
    String titre;
    String auteur;
    int annee;
}

public class Exercice1 {
    public static void main(String[] args) {
        Livre l1 = new Livre();
        l1.titre = "La Boite a merveilles";
        l1.auteur = "Sefrioui";
        l1.annee = 1954;

        Livre l2 = new Livre();
        l2.titre = "Le Passe simple";
        l2.auteur = "Chraibi";
        l2.annee = 1954;

        Livre l3 = new Livre();
        l3.titre = "Clean Code";
        l3.auteur = "Martin";
        l3.annee = 2008;

        System.out.println(l1.titre + " - " + l1.auteur + " (" + l1.annee + ")");
        System.out.println(l2.titre + " - " + l2.auteur + " (" + l2.annee + ")");
        System.out.println(l3.titre + " - " + l3.auteur + " (" + l3.annee + ")");
    }
}
